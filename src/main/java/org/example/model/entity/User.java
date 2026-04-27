package org.example.model.entity;

public class User extends Person {
    public enum Role {ADMIN, RECEPTIONIST}

    private String password;
    private Role role;

    public User(int id, String name, String email, String password, Role role) {
        super(id, name, email);
        this.password = password;
        this.role = role;
    }

    public User(int id, String name, String email, Role role) {
        super(id, name, email);
        this.role = role;
    }

    public User(String name, String email, String password, Role role) {
        super(name, email);
        this.password = password;
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }

    @Override
    public String toString() {
        return STR."User{password='\{password}', role=\{role}}";
    }
}
