package com.example.komunalreport.domain;

public enum ReportStatus {
    PRANUAR("Pranuar"),
    NE_SHQYRTIM("Në shqyrtim"),
    ZGJIDHUR("Zgjidhur");

    private final String displayName;

    ReportStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
