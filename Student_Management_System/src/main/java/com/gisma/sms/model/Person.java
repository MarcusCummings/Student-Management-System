package com.gisma.sms.model;

public abstract class Person {
    private final String id;
    private String name;
    private String email;

    protected Person(String id, String name, String email) {
        this.id = requireText(id, "Student ID");
        setName(name);
        setEmail(email);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public void setEmail(String email) {
        String value = requireText(email, "Email");
        if (!value.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        this.email = value;
    }

    protected static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }
}
