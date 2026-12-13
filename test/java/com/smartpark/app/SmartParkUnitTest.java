package com.smartpark.app;

import com.smartpark.app.interfaces.PaymentProcessor;
import com.smartpark.app.model.Admin;
import com.smartpark.app.model.Booking;
import com.smartpark.app.model.CashPayment;
import com.smartpark.app.model.Customer;
import com.smartpark.app.model.ParkingSlot;
import com.smartpark.app.model.Payment;
import com.smartpark.app.model.UpiPayment;
import com.smartpark.app.model.User;
import com.smartpark.app.model.Vehicle;
import com.smartpark.app.services.BookingManager;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;
import com.smartpark.app.utils.ValidationUtils;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * Unit tests verifying OOP principles, validation, duration billing, and simulated payments.
 */
public class SmartParkUnitTest {

    @Test
    public void testUserInheritanceAndPolymorphism() {
        User customer = new Customer("U1", "Aarav", "9876543210", "aarav@test.com", "pass123");
        User admin = new Admin("A1", "Admin", "9999999999", "admin@test.com", "admin123");

        assertFalse(customer.canManageSlots());
        assertTrue(admin.canManageSlots());
        assertEquals("SmartPark Driver Dashboard", customer.getDashboardTitle());
        assertEquals("SmartPark Admin Control Center", admin.getDashboardTitle());
        assertEquals(Constants.ROLE_CUSTOMER, customer.getRole());
        assertEquals(Constants.ROLE_ADMIN, admin.getRole());
    }

    @Test
    public void testPaymentPolymorphism() {
        Payment upi = new UpiPayment("BK-001", 80.0, "driver@upi");
        Payment cash = new CashPayment("BK-002", 40.0);

        PaymentProcessor upiProcessor = upi;
        PaymentProcessor cashProcessor = cash;

        assertTrue(upiProcessor.processPayment());
        assertTrue(cashProcessor.processPayment());

        assertEquals(Constants.PAYMENT_UPI, upiProcessor.getPaymentMethodName());
        assertEquals(Constants.PAYMENT_CASH, cashProcessor.getPaymentMethodName());
        assertEquals(Constants.PAYMENT_STATUS_PAID, upi.getStatus());
        assertEquals(Constants.PAYMENT_STATUS_PENDING, cash.getStatus());
        assertNotNull(upi.getTransactionReference());
        assertTrue(upiProcessor.getReceiptSummary().contains("driver@upi"));
        assertTrue(cashProcessor.getReceiptSummary().contains("CASH-"));
    }

    @Test
    public void testEncapsulationModels() {
        ParkingSlot slot = new ParkingSlot("S1", "A-01", Constants.TYPE_TWO_WHEELER, Constants.SLOT_AVAILABLE, 20.0);
        assertTrue(slot.isAvailable());
        assertFalse(slot.isOccupied());
        slot.setStatus(Constants.SLOT_OCCUPIED);
        assertTrue(slot.isOccupied());

        Vehicle vehicle = new Vehicle("V1", "U1", "MH12AB1234", Constants.TYPE_TWO_WHEELER);
        assertEquals("MH12AB1234", vehicle.getRegistrationNumber());

        Booking booking = new Booking();
        booking.setBookingId("BK-100");
        booking.setExpectedDurationHours(3);
        assertEquals("BK-100", booking.getBookingId());
        assertEquals(3, booking.getExpectedDurationHours());
    }

    @Test
    public void testValidationUtils() {
        assertTrue(ValidationUtils.isValidName("Aarav Sharma"));
        assertFalse(ValidationUtils.isValidName("A"));

        assertTrue(ValidationUtils.isValidEmail("user@smartpark.com"));
        assertFalse(ValidationUtils.isValidEmail("invalid-email"));

        assertTrue(ValidationUtils.isValidPhone("9876543210"));
        assertFalse(ValidationUtils.isValidPhone("12345"));

        assertTrue(ValidationUtils.isValidPassword("secret123"));
        assertFalse(ValidationUtils.isValidPassword("123"));

        assertTrue(ValidationUtils.isValidVehicleNumber("MH12AB1234"));
        assertFalse(ValidationUtils.isValidVehicleNumber("12"));
        assertEquals("MH12AB1234", ValidationUtils.normalizeVehicleNumber("  mh12ab1234 "));
    }

    @Test
    public void testBillingCalculations() {
        assertEquals(80.0, BookingManager.calculateEstimatedCharge(40.0, 2), 0.001);
        assertEquals(20.0, BookingManager.calculateEstimatedCharge(20.0, 0), 0.001);

        long start = 1_000_000L;
        // 10 minutes -> minimum 1 billable hour
        assertEquals(1, DateTimeUtils.calculateBillableHours(start, start + 10 * 60 * 1000L));
        // 90 minutes -> rounds up to 2 billable hours
        assertEquals(2, DateTimeUtils.calculateBillableHours(start, start + 90 * 60 * 1000L));
    }
}
