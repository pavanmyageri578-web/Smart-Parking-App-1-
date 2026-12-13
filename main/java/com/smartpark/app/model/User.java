package com.smartpark.app.model;

/**
 * OOP Principles Demonstrated:
 * 1. Encapsulation: All fields are private and exposed via public getters/setters.
 * 2. Inheritance & Abstraction: Abstract base class extended by Customer and Admin.
 */
public abstract class User {

    private String userId;
    private String name;
    private String phone;
    private String email;
    private String password;
    private String role;

    protected User() {
    }

    protected User(String userId, String name, String phone, String email, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    /**
     * Polymorphic methods overridden by Customer and Admin subclasses.
     */
    public abstract String getDashboardTitle();

    public abstract boolean canManageSlots();

    public abstract String getRoleDescription();
}
