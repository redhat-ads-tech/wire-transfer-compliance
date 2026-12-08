package com.acme.wire.compliance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransactionParserTest {

    @Test
    void parseDomesticTransaction() {
        String json = """
            {
              "transactionId": "TXN-001",
              "amount": 5000.00,
              "currency": "USD",
              "type": "DOMESTIC",
              "source": { "name": "Alice Smith", "country": "US" },
              "destination": { "name": "Bob Jones", "country": "US" }
            }
            """;
        TransactionParser parser = new TransactionParser(json);
        assertEquals("TXN-001", parser.getTransactionId());
        assertEquals(5000.00, parser.getAmount(), 0.01);
        assertEquals("USD", parser.getCurrency());
        assertEquals("US", parser.getSourceCountry());
        assertEquals("US", parser.getDestinationCountry());
        assertEquals("Alice Smith", parser.getSender());
        assertEquals("Bob Jones", parser.getReceiver());
        assertEquals("DOMESTIC", parser.getType());
    }

    @Test
    void parseInternationalTransaction() {
        String json = """
            {
              "transactionId": "TXN-002",
              "amount": 25000.00,
              "currency": "EUR",
              "type": "INTERNATIONAL",
              "source": { "name": "Corp A", "country": "DE" },
              "destination": { "name": "Corp B", "country": "US" }
            }
            """;
        TransactionParser parser = new TransactionParser(json);
        assertEquals("TXN-002", parser.getTransactionId());
        assertEquals(25000.00, parser.getAmount(), 0.01);
        assertEquals("EUR", parser.getCurrency());
        assertEquals("DE", parser.getSourceCountry());
        assertEquals("US", parser.getDestinationCountry());
    }

    @Test
    void parseMinimalTransaction() {
        String json = "{\"amount\": 100}";
        TransactionParser parser = new TransactionParser(json);
        assertEquals("UNKNOWN", parser.getTransactionId());
        assertEquals(100.0, parser.getAmount(), 0.01);
        assertEquals("USD", parser.getCurrency());
        assertEquals("US", parser.getSourceCountry());
        assertEquals("Unknown", parser.getSender());
    }

    @Test
    void rawDataPreservesAllFields() {
        String json = """
            {
              "transactionId": "TXN-003",
              "amount": 1500,
              "memo": "Invoice payment"
            }
            """;
        TransactionParser parser = new TransactionParser(json);
        assertEquals("Invoice payment", parser.getRawData().getString("memo"));
    }
}
