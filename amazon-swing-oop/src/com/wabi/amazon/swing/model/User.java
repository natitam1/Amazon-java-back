package com.wabi.amazon.swing.model;

import java.time.Instant;

public class User implements Identifiable {
    private String id;
    private String email;
    private String firstName;
    private String passwordHash;
    private Role role;
    private Instant created;

    public User() {
    }

    public User(String id, String email, String firstName, String passwordHash, Role role, Instant created) {
        this.id = id;
        this.email = email;
        this.firstName = firstName;
        this.passwordHash = passwordHash;
        this.role = role;
        this.created = created;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Instant getCreated() {
        return created;
    }

    public void setCreated(Instant created) {
        this.created = created;
    }
}
