package com.smartpark.app.model;

/**
 * Encapsulation: Represents a user's vehicle with private fields and public getters/setters.
 */
public class Vehicle {

    private String vehicleId;
    private String userId;
    private String registrationNumber;
    private String vehicleType;

    public Vehicle() {
    }

    public Vehicle(String vehicleId, String userId, String registrationNumber, String vehicleType) {
        this.vehicleId = vehicleId;
        this.userId = userId;
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }
}
