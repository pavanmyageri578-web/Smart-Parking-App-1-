package com.smartpark.app.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface VehicleDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(VehicleEntity vehicle);

    @Query("SELECT * FROM vehicles WHERE userId = :userId")
    List<VehicleEntity> getVehiclesByUser(String userId);

    @Query("SELECT * FROM vehicles WHERE registrationNumber = :regNo LIMIT 1")
    VehicleEntity findByRegistrationNumber(String regNo);
}
