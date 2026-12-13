package com.smartpark.app.utils;

/**
 * Application-wide constants for roles, slot statuses, vehicle types, booking statuses, and pricing.
 */
public final class Constants {

    private Constants() {
        // Prevent instantiation
    }

    // User Roles
    public static final String ROLE_CUSTOMER = "CUSTOMER";
    public static final String ROLE_ADMIN = "ADMIN";

    // Slot Availability Statuses
    public static final String SLOT_AVAILABLE = "AVAILABLE";
    public static final String SLOT_OCCUPIED = "OCCUPIED";
    public static final String SLOT_RESERVED = "RESERVED";

    // Vehicle / Parking Types
    public static final String TYPE_TWO_WHEELER = "Two Wheeler";
    public static final String TYPE_FOUR_WHEELER = "Four Wheeler";

    // Hourly Rates (in INR)
    public static final double RATE_TWO_WHEELER = 20.0;
    public static final double RATE_FOUR_WHEELER = 40.0;

    // Booking Statuses
    public static final String BOOKING_RESERVED = "RESERVED";
    public static final String BOOKING_ACTIVE = "ACTIVE";
    public static final String BOOKING_COMPLETED = "COMPLETED";
    public static final String BOOKING_CANCELLED = "CANCELLED";

    // Payment Methods & Statuses (Simulated)
    public static final String PAYMENT_UPI = "UPI (Simulated)";
    public static final String PAYMENT_CASH = "Cash at Counter";
    public static final String PAYMENT_STATUS_PAID = "PAID";
    public static final String PAYMENT_STATUS_PENDING = "PENDING_CASH";
    public static final String PAYMENT_STATUS_REFUNDED = "CANCELLED";

    // Intent Extras
    public static final String EXTRA_SLOT_ID = "extra_slot_id";
    public static final String EXTRA_BOOKING_ID = "extra_booking_id";
    public static final String EXTRA_IS_EXIT_RECEIPT = "extra_is_exit_receipt";

    // Default Demo Credentials
    public static final String DEFAULT_ADMIN_EMAIL = "admin@smartpark.com";
    public static final String DEFAULT_ADMIN_PASS = "admin123";
    public static final String DEFAULT_USER_EMAIL = "user@smartpark.com";
    public static final String DEFAULT_USER_PASS = "user123";
}
