package com.smartpark.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "parking_slots", indices = {@Index(value = {"slotNumber"}, unique = true)})
public class ParkingSlotEntity {

    @PrimaryKey
    @NonNull
    public String slotId;
    public String slotNumber;
    public String parkingType;
    public String status;
    public double hourlyRate;

    public ParkingSlotEntity(@NonNull String slotId, String slotNumber, String parkingType, String status, double hourlyRate) {
        this.slotId = slotId;
        this.slotNumber = slotNumber;
        this.parkingType = parkingType;
        this.status = status;
        this.hourlyRate = hourlyRate;
    }
}
