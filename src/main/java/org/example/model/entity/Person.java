package org.example.model.entity;

public abstract class Person {
    private int id;
    private String name;
    private String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
