package com.smartpark.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "vehicles")
public class VehicleEntity {

    @PrimaryKey
    @NonNull
    public String vehicleId;
    public String userId;
    public String registrationNumber;
    public String vehicleType;

    public VehicleEntity(@NonNull String vehicleId, String userId, String registrationNumber, String vehicleType) {
        this.vehicleId = vehicleId;
        this.userId = userId;
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
    }
}
