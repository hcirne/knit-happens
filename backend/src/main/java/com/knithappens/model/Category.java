package com.knithappens.model;

/** Must match the CHECK constraint in V1__initial_schema.sql. */
public enum Category {
    SWEATERS("Sweaters"),
    HATS("Hats"),
    SOCKS("Socks"),
    SHAWLS("Shawls"),
    BLANKETS("Blankets");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
