package com.example.komunalreport.domain;

public enum ReportCategory {
    RRUGE("Rrugë dhe trotuare"),
    NDRICIM("Ndriçim publik"),
    MBETURINA("Mbeturina"),
    UJESJELLES("Ujësjellës dhe kanalizim"),
    TJETER("Tjetër");

    private final String displayName;

    ReportCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
