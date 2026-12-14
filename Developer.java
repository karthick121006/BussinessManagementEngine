package com.business.model;

public class Developer extends Employee {
    private final String programmingLanguage;

    public Developer(int id, String name, double salary, String programmingLanguage) {
        super(id, name, salary);
        if (programmingLanguage == null || programmingLanguage.isBlank()) {
            throw new IllegalArgumentException("Programming language cannot be empty.");
        }
        this.programmingLanguage = programmingLanguage.trim();
    }

    public String getProgrammingLanguage() { return programmingLanguage; }

    @Override
    public String getRole() { return "Developer"; }
}
