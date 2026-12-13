package com.smartpark.app.model;

import com.smartpark.app.interfaces.PaymentProcessor;
import com.smartpark.app.utils.DateTimeUtils;

/**
 * Abstraction & Polymorphism: Abstract Payment base class implementing PaymentProcessor.
 * Subclasses UpiPayment and CashPayment override payment execution and receipt formatting.
 */
public abstract class Payment implements PaymentProcessor {

    private String paymentId;
    private String bookingId;
    private double amount;
    private String paymentDate;
    private String status;
    private String transactionReference;

    protected Payment(String bookingId, double amount) {
        this.paymentId = DateTimeUtils.generateUniqueId("PAY");
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentDate = DateTimeUtils.getCurrentDateTimeFormatted();
        this.status = "INITIATED";
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }
}
