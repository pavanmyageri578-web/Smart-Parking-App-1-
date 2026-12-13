package com.smartpark.app.services;

import android.content.Context;

import com.smartpark.app.database.DatabaseHelper;
import com.smartpark.app.model.Booking;
import com.smartpark.app.model.Payment;
import com.smartpark.app.utils.DateTimeUtils;
import com.smartpark.app.utils.ValidationUtils;

import java.util.List;

/**
 * Coordinates booking creation, atomic double-booking prevention, polymorphic payment execution,
 * cancellation, and parking exit charge calculations.
 */
public class BookingManager {

    private final DatabaseHelper dbHelper;

    public BookingManager(Context context) {
        this.dbHelper = DatabaseHelper.getInstance(context);
    }

    public static double calculateEstimatedCharge(double hourlyRate, int durationHours) {
        int safeHours = Math.max(1, durationHours);
        return hourlyRate * safeHours;
    }

    public Booking bookSlot(String userId, String userName, String slotId,
                            String vehicleNumber, String vehicleType, int expectedHours) {
        String normalizedVehicle = ValidationUtils.normalizeVehicleNumber(vehicleNumber);
        if (!ValidationUtils.isValidVehicleNumber(normalizedVehicle) || expectedHours <= 0) {
            return null;
        }
        return dbHelper.createBookingAtomically(
                userId,
                userName,
                slotId,
                normalizedVehicle,
                vehicleType,
                expectedHours
        );
    }

    public boolean processBookingPayment(String bookingId, Payment payment) {
        if (payment == null) {
            return false;
        }
        return dbHelper.completePaymentAtomically(bookingId, payment);
    }

    public boolean cancelBooking(String bookingId) {
        return dbHelper.cancelBookingAtomically(bookingId);
    }

    public Booking exitParking(String bookingId) {
        return dbHelper.exitParkingAtomically(bookingId);
    }

    public double previewExitCharge(Booking booking) {
        if (booking == null) {
            return 0.0;
        }
        int actualHours = DateTimeUtils.calculateBillableHours(
                booking.getStartTimeMillis(),
                System.currentTimeMillis()
        );
        return actualHours * booking.getHourlyRate();
    }

    public Booking getBookingById(String bookingId) {
        return dbHelper.getBookingById(bookingId);
    }

    public List<Booking> getUserActiveBookings(String userId) {
        return dbHelper.getActiveBookingsByUser(userId);
    }

    public List<Booking> getUserBookingHistory(String userId) {
        return dbHelper.getHistoryBookingsByUser(userId);
    }

    public List<Booking> getAllBookings() {
        return dbHelper.getAllBookings();
    }
}
