package com.smartpark.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "payments")
public class PaymentEntity {

    @PrimaryKey
    @NonNull
    public String paymentId;
    public String bookingId;
    public double amount;
    public String paymentMethod;
    public String paymentDate;
    public String status;
    public String transactionReference;

    public PaymentEntity(@NonNull String paymentId, String bookingId, double amount,
                         String paymentMethod, String paymentDate, String status, String transactionReference) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.status = status;
        this.transactionReference = transactionReference;
    }
}
