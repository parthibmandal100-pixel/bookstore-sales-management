package com.bookstore.model;

/** Abstract parent class used to demonstrate inheritance and abstraction. */
public abstract class PersonRecord {
    private final String displayName;

    protected PersonRecord(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public abstract String getRecordType();
}
