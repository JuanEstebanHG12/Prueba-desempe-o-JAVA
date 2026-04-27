package org.example.model.entity;

public class Guest extends Person {
    private boolean isActive;
    private String document;

    public Guest(String name, String email, boolean isActive, String document) {
        super(name, email);
        this.isActive = isActive;
        this.document = document;
    }
}
