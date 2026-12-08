package com.acme.wire.compliance;

import java.time.Instant;

public class ComplianceCheck {

    private String id;
    private String transactionId;
    private Instant timestamp;
    private String ruleId;
    private String ruleName;
    private String status;
    private String details;

    public ComplianceCheck() {}

    public ComplianceCheck(String id, String transactionId, String ruleId,
                           String ruleName, String status, String details) {
        this.id = id;
        this.transactionId = transactionId;
        this.timestamp = Instant.now();
        this.ruleId = ruleId;
        this.ruleName = ruleName;
        this.status = status;
        this.details = details;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
    public String getRuleId() { return ruleId; }
    public void setRuleId(String ruleId) { this.ruleId = ruleId; }
    public String getRuleName() { return ruleName; }
    public void setRuleName(String ruleName) { this.ruleName = ruleName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
