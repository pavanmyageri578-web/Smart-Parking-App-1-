package com.smartpark.app.model;

import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;

/**
 * Polymorphism: Simulated UPI payment strategy overriding Payment methods.
 * Academic simulation only — never collects or transmits real banking credentials.
 */
public class UpiPayment extends Payment {

    private String upiId;

    public UpiPayment(String bookingId, double amount, String upiId) {
        super(bookingId, amount);
        this.upiId = (upiId == null || upiId.trim().isEmpty()) ? "demo@upi" : upiId.trim();
    }

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean processPayment() {
        setTransactionReference(DateTimeUtils.generateUniqueId("UPI"));
        setStatus(Constants.PAYMENT_STATUS_PAID);
        setPaymentDate(DateTimeUtils.getCurrentDateTimeFormatted());
        return true;
    }

    @Override
    public String getPaymentMethodName() {
        return Constants.PAYMENT_UPI;
    }

    @Override
    public String getReceiptSummary() {
        return "Simulated UPI Payment (" + upiId + ") | Ref: " + getTransactionReference();
    }
}
