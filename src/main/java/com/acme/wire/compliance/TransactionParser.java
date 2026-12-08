package com.acme.wire.compliance;

import org.json.JSONObject;

public class TransactionParser {

    private final JSONObject data;

    public TransactionParser(String json) {
        this.data = new JSONObject(json);
    }

    public String getTransactionId() {
        return data.optString("transactionId", "UNKNOWN");
    }

    public double getAmount() {
        return data.optDouble("amount", 0.0);
    }

    public String getCurrency() {
        return data.optString("currency", "USD");
    }

    public String getSourceCountry() {
        JSONObject source = data.optJSONObject("source");
        return source != null ? source.optString("country", "US") : "US";
    }

    public String getDestinationCountry() {
        JSONObject destination = data.optJSONObject("destination");
        return destination != null ? destination.optString("country", "US") : "US";
    }

    public String getSender() {
        JSONObject source = data.optJSONObject("source");
        return source != null ? source.optString("name", "Unknown") : "Unknown";
    }

    public String getReceiver() {
        JSONObject destination = data.optJSONObject("destination");
        return destination != null ? destination.optString("name", "Unknown") : "Unknown";
    }

    public String getType() {
        return data.optString("type", "DOMESTIC");
    }

    public JSONObject getRawData() {
        return data;
    }
}
