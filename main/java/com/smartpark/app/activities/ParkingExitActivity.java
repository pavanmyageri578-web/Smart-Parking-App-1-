package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.smartpark.app.R;
import com.smartpark.app.model.Booking;
import com.smartpark.app.services.BookingManager;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;

/**
 * Handles Parking Exit: computes actual duration & final charges, releases the slot,
 * and shows the final exit receipt.
 */
public class ParkingExitActivity extends AppCompatActivity {

    private BookingManager bookingManager;
    private Booking booking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_parking_exit);

        bookingManager = new BookingManager(this);
        String bookingId = getIntent().getStringExtra(Constants.EXTRA_BOOKING_ID);
        booking = bookingId == null ? null : bookingManager.getBookingById(bookingId);

        if (booking == null
                || Constants.BOOKING_COMPLETED.equals(booking.getBookingStatus())
                || Constants.BOOKING_CANCELLED.equals(booking.getBookingStatus())) {
            Toast.makeText(this, "Active booking not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        ImageButton btnBack = findViewById(R.id.btnBack);
        TextView tvExitDetails = findViewById(R.id.tvExitDetails);
        TextView tvFinalExitAmount = findViewById(R.id.tvFinalExitAmount);
        MaterialButton btnConfirmExit = findViewById(R.id.btnConfirmExit);

        btnBack.setOnClickListener(v -> finish());

        long now = System.currentTimeMillis();
        int actualHours = DateTimeUtils.calculateBillableHours(booking.getStartTimeMillis(), now);
        double finalCharge = bookingManager.previewExitCharge(booking);

        StringBuilder summary = new StringBuilder();
        summary.append("Booking ID: ").append(booking.getBookingId()).append("\n")
                .append("Slot Number: ").append(booking.getSlotNumber()).append("\n")
                .append("Vehicle: ").append(booking.getVehicleNumber())
                .append(" (").append(booking.getVehicleType()).append(")\n")
                .append("Entry Time: ").append(booking.getBookingDate()).append("\n")
                .append("Exit Time: ").append(DateTimeUtils.formatDateTime(now)).append("\n")
                .append("Expected Duration: ").append(booking.getExpectedDurationHours()).append(" hr(s)\n")
                .append("Actual Billable Duration: ").append(actualHours).append(" hr(s) (min 1 hr)\n")
                .append("Hourly Rate: ").append(DateTimeUtils.formatCurrency(booking.getHourlyRate())).append(" / hr\n")
                .append("Payment Status: ").append(booking.getPaymentStatus());

        tvExitDetails.setText(summary.toString());
        tvFinalExitAmount.setText(DateTimeUtils.formatCurrency(finalCharge));

        btnConfirmExit.setOnClickListener(v -> {
            Booking completed = bookingManager.exitParking(booking.getBookingId());
            if (completed == null) {
                Toast.makeText(this, "Failed to complete parking exit", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, "Slot " + completed.getSlotNumber() + " released!", Toast.LENGTH_SHORT).show();
            Intent receiptIntent = new Intent(this, ReceiptActivity.class);
            receiptIntent.putExtra(Constants.EXTRA_BOOKING_ID, completed.getBookingId());
            receiptIntent.putExtra(Constants.EXTRA_IS_EXIT_RECEIPT, true);
            startActivity(receiptIntent);
            finish();
        });
    }
}
