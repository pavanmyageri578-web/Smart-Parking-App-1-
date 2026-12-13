package com.smartpark.app.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface BookingDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    void insert(BookingEntity booking);

    @Update
    void update(BookingEntity booking);

    @Query("SELECT * FROM bookings WHERE bookingId = :bookingId LIMIT 1")
    BookingEntity getBookingById(String bookingId);

    @Query("SELECT * FROM bookings WHERE userId = :userId AND bookingStatus IN ('ACTIVE', 'RESERVED') ORDER BY startTimeMillis DESC")
    List<BookingEntity> getActiveBookingsByUser(String userId);

    @Query("SELECT * FROM bookings WHERE userId = :userId AND bookingStatus IN ('COMPLETED', 'CANCELLED') ORDER BY startTimeMillis DESC")
    List<BookingEntity> getHistoryBookingsByUser(String userId);

    @Query("SELECT * FROM bookings WHERE userId = :userId ORDER BY startTimeMillis DESC")
    List<BookingEntity> getAllBookingsByUser(String userId);

    @Query("SELECT * FROM bookings ORDER BY startTimeMillis DESC")
    List<BookingEntity> getAllBookings();

    @Query("SELECT COUNT(*) FROM bookings")
    int getTotalBookingCount();
}
