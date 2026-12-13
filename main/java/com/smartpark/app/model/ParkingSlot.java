package com.smartpark.app.model;

import com.smartpark.app.utils.Constants;

/**
 * Encapsulation: Represents an individual parking slot with availability status and hourly rate.
 */
public class ParkingSlot {

    private String slotId;
    private String slotNumber;
    private String parkingType;
    private String status;
    private double hourlyRate;

    public ParkingSlot() {
    }

    public ParkingSlot(String slotId, String slotNumber, String parkingType, String status, double hourlyRate) {
        this.slotId = slotId;
        this.slotNumber = slotNumber;
        this.parkingType = parkingType;
        this.status = status;
        this.hourlyRate = hourlyRate;
    }

    public String getSlotId() {
        return slotId;
    }

    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(String slotNumber) {
        this.slotNumber = slotNumber;
    }

    public String getParkingType() {
        return parkingType;
    }

    public void setParkingType(String parkingType) {
        this.parkingType = parkingType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public boolean isAvailable() {
        return Constants.SLOT_AVAILABLE.equalsIgnoreCase(status);
    }

    public boolean isOccupied() {
        return Constants.SLOT_OCCUPIED.equalsIgnoreCase(status);
    }

    public boolean isReserved() {
        return Constants.SLOT_RESERVED.equalsIgnoreCase(status);
    }
}
