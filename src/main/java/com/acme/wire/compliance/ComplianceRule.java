package com.acme.wire.compliance;

public class ComplianceRule {

    private String id;
    private String name;
    private String description;
    private double threshold;
    private boolean enabled;

    public ComplianceRule() {}

    public ComplianceRule(String id, String name, String description,
                          double threshold, boolean enabled) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.threshold = threshold;
        this.enabled = enabled;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getThreshold() { return threshold; }
    public void setThreshold(double threshold) { this.threshold = threshold; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}
