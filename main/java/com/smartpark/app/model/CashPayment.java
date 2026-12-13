package com.smartpark.app.model;

import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;

/**
 * Polymorphism: Simulated Cash-at-counter payment strategy overriding Payment methods.
 */
public class CashPayment extends Payment {

    private String counterReceiptCode;

    public CashPayment(String bookingId, double amount) {
        super(bookingId, amount);
    }

    public String getCounterReceiptCode() {
        return counterReceiptCode;
    }

    public void setCounterReceiptCode(String counterReceiptCode) {
        this.counterReceiptCode = counterReceiptCode;
    }

    @Override
    public boolean processPayment() {
        this.counterReceiptCode = DateTimeUtils.generateUniqueId("CASH");
        setTransactionReference(this.counterReceiptCode);
        setStatus(Constants.PAYMENT_STATUS_PENDING);
        setPaymentDate(DateTimeUtils.getCurrentDateTimeFormatted());
        return true;
    }

    @Override
    public String getPaymentMethodName() {
        return Constants.PAYMENT_CASH;
    }

    @Override
    public String getReceiptSummary() {
        return "Pay Cash at Exit Counter | Slip: " + counterReceiptCode;
    }
}
