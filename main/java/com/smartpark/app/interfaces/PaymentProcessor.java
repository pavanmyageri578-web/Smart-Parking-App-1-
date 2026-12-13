package com.smartpark.app.interfaces;

/**
 * Abstraction & Polymorphism: Contract implemented by different payment strategies (UPI, Cash).
 */
public interface PaymentProcessor {
    boolean processPayment();

    String getPaymentMethodName();

    String getReceiptSummary();
}
