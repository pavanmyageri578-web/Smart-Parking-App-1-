package com.smartpark.app.model;

import com.smartpark.app.utils.Constants;

/**
 * Inheritance & Polymorphism: Admin extends User and overrides role permissions to manage slots and users.
 */
public class Admin extends User {

    private String adminDepartment;

    public Admin() {
        setRole(Constants.ROLE_ADMIN);
        this.adminDepartment = "Operations";
    }

    public Admin(String userId, String name, String phone, String email, String password) {
        super(userId, name, phone, email, password, Constants.ROLE_ADMIN);
        this.adminDepartment = "Operations";
    }

    public String getAdminDepartment() {
        return adminDepartment;
    }

    public void setAdminDepartment(String adminDepartment) {
        this.adminDepartment = adminDepartment;
    }

    @Override
    public String getDashboardTitle() {
        return "SmartPark Admin Control Center";
    }

    @Override
    public boolean canManageSlots() {
        return true;
    }

    @Override
    public String getRoleDescription() {
        return "Administrator - Manages slots, monitors bookings, and views registered users.";
    }
}
