package com.smartpark.app.model;

import com.smartpark.app.utils.Constants;

/**
 * Inheritance & Polymorphism: Customer extends User and customizes dashboard and permission behavior.
 */
public class Customer extends User {

    private String preferredVehicleNumber;

    public Customer() {
        setRole(Constants.ROLE_CUSTOMER);
    }

    public Customer(String userId, String name, String phone, String email, String password) {
        super(userId, name, phone, email, password, Constants.ROLE_CUSTOMER);
    }

    public String getPreferredVehicleNumber() {
        return preferredVehicleNumber;
    }

    public void setPreferredVehicleNumber(String preferredVehicleNumber) {
        this.preferredVehicleNumber = preferredVehicleNumber;
    }

    @Override
    public String getDashboardTitle() {
        return "SmartPark Driver Dashboard";
    }

    @Override
    public boolean canManageSlots() {
        return false;
    }

    @Override
    public String getRoleDescription() {
        return "Customer - Can browse slots, book parking, pay, and exit parking.";
    }
}
