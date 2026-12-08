package com.acme.wire.compliance;

import jakarta.enterprise.context.ApplicationScoped;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@ApplicationScoped
public class ComplianceService {

    private final List<ComplianceRule> rules = List.of(
        new ComplianceRule("AML-001", "Large Transaction Threshold",
            "Flags transactions exceeding the reporting threshold", 10000.0, true),
        new ComplianceRule("KYC-001", "International Wire Review",
            "Requires review for cross-border transfers", 0.0, true),
        new ComplianceRule("AML-002", "High Value International",
            "Flags international transfers over $5000", 5000.0, true)
    );

    private final List<ComplianceCheck> checks = new CopyOnWriteArrayList<>();

    public List<ComplianceCheck> checkTransaction(String transactionJson) {
        TransactionParser parser = new TransactionParser(transactionJson);
        List<ComplianceCheck> results = new ArrayList<>();

        for (ComplianceRule rule : rules) {
            if (!rule.isEnabled()) continue;
            String status = evaluate(rule, parser);
            String details = buildDetails(rule, parser, status);
            ComplianceCheck check = new ComplianceCheck(
                UUID.randomUUID().toString(),
                parser.getTransactionId(),
                rule.getId(), rule.getName(),
                status, details
            );
            results.add(check);
        }
        checks.addAll(results);
        return results;
    }

    private String evaluate(ComplianceRule rule, TransactionParser tx) {
        return switch (rule.getId()) {
            case "AML-001" -> tx.getAmount() > rule.getThreshold() ? "FAIL" : "PASS";
            case "KYC-001" -> tx.getSourceCountry().equals(tx.getDestinationCountry()) ? "PASS" : "REVIEW";
            case "AML-002" -> {
                boolean international = !tx.getSourceCountry().equals(tx.getDestinationCountry());
                yield (international && tx.getAmount() > rule.getThreshold()) ? "FAIL" : "PASS";
            }
            default -> "PASS";
        };
    }

    private String buildDetails(ComplianceRule rule, TransactionParser tx, String status) {
        JSONObject detail = new JSONObject();
        detail.put("rule", rule.getName());
        detail.put("amount", tx.getAmount());
        detail.put("currency", tx.getCurrency());
        detail.put("sourceCountry", tx.getSourceCountry());
        detail.put("destinationCountry", tx.getDestinationCountry());
        detail.put("result", status);
        return detail.toString();
    }

    public List<ComplianceCheck> listChecks() {
        return Collections.unmodifiableList(checks);
    }

    public ComplianceCheck getCheck(String id) {
        return checks.stream()
            .filter(c -> c.getId().equals(id))
            .findFirst().orElse(null);
    }

    public List<ComplianceRule> getRules() {
        return rules;
    }

    public String getReport() {
        long total = checks.size();
        long passed = checks.stream().filter(c -> "PASS".equals(c.getStatus())).count();
        long failed = checks.stream().filter(c -> "FAIL".equals(c.getStatus())).count();
        long review = checks.stream().filter(c -> "REVIEW".equals(c.getStatus())).count();

        JSONObject report = new JSONObject();
        report.put("totalChecks", total);
        report.put("passed", passed);
        report.put("failed", failed);
        report.put("review", review);
        report.put("flaggedTransactions", failed + review);
        return report.toString();
    }
}
