package com.smartpark.app.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface PaymentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(PaymentEntity payment);

    @Query("SELECT * FROM payments WHERE bookingId = :bookingId LIMIT 1")
    PaymentEntity getPaymentByBookingId(String bookingId);

    @Query("SELECT * FROM payments ORDER BY paymentDate DESC")
    List<PaymentEntity> getAllPayments();
}
