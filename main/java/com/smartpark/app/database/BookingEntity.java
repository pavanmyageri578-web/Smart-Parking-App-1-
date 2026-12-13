package com.smartpark.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bookings")
public class BookingEntity {

    @PrimaryKey
    @NonNull
    public String bookingId;
    public String userId;
    public String userName;
    public String slotId;
    public String slotNumber;
    public String vehicleNumber;
    public String vehicleType;
    public String bookingDate;
    public long startTimeMillis;
    public long endTimeMillis;
    public int expectedDurationHours;
    public int actualDurationHours;
    public double hourlyRate;
    public double estimatedAmount;
    public double finalAmount;
    public String paymentMethod;
    public String paymentStatus;
    public String paymentReference;
    public String bookingStatus;

    public BookingEntity(@NonNull String bookingId) {
        this.bookingId = bookingId;
    }
}
