package com.smartpark.app.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ParkingSlotDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertAll(List<ParkingSlotEntity> slots);

    @Insert(onConflict = OnConflictStrategy.ABORT)
    void insert(ParkingSlotEntity slot);

    @Update
    void update(ParkingSlotEntity slot);

    @Query("DELETE FROM parking_slots WHERE slotId = :slotId")
    int deleteById(String slotId);

    @Query("SELECT * FROM parking_slots ORDER BY slotNumber ASC")
    List<ParkingSlotEntity> getAllSlots();

    @Query("SELECT * FROM parking_slots WHERE status = :status ORDER BY slotNumber ASC")
    List<ParkingSlotEntity> getSlotsByStatus(String status);

    @Query("SELECT * FROM parking_slots WHERE slotId = :slotId LIMIT 1")
    ParkingSlotEntity getSlotById(String slotId);

    @Query("SELECT * FROM parking_slots WHERE UPPER(slotNumber) = UPPER(:slotNumber) LIMIT 1")
    ParkingSlotEntity getSlotByNumber(String slotNumber);

    @Query("UPDATE parking_slots SET status = :status WHERE slotId = :slotId")
    int updateSlotStatus(String slotId, String status);

    @Query("SELECT COUNT(*) FROM parking_slots")
    int getTotalCount();

    @Query("SELECT COUNT(*) FROM parking_slots WHERE status = :status")
    int getCountByStatus(String status);
}
