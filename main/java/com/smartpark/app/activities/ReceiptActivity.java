package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.smartpark.app.R;
import com.smartpark.app.model.Booking;
import com.smartpark.app.services.BookingManager;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;
import com.smartpark.app.utils.SessionManager;

/**
 * Displays Booking Confirmation Receipt or Final Exit Receipt.
 */
public class ReceiptActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receipt);

        BookingManager bookingManager = new BookingManager(this);
        SessionManager sessionManager = new SessionManager(this);

        String bookingId = getIntent().getStringExtra(Constants.EXTRA_BOOKING_ID);
        boolean isExitReceipt = getIntent().getBooleanExtra(Constants.EXTRA_IS_EXIT_RECEIPT, false);

        Booking booking = bookingId == null ? null : bookingManager.getBookingById(bookingId);
        if (booking == null) {
            Toast.makeText(this, "Receipt not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView tvReceiptTitle = findViewById(R.id.tvReceiptTitle);
        TextView tvReceiptSubtitle = findViewById(R.id.tvReceiptSubtitle);
        TextView tvReceiptBookingId = findViewById(R.id.tvReceiptBookingId);
        TextView tvReceiptDetails = findViewById(R.id.tvReceiptDetails);
        TextView tvReceiptAmount = findViewById(R.id.tvReceiptAmount);
        MaterialButton btnViewMyBookings = findViewById(R.id.btnViewMyBookings);
        MaterialButton btnBackHome = findViewById(R.id.btnBackHome);

        if (isExitReceipt) {
            tvReceiptTitle.setText("Parking Exit Completed!");
            tvReceiptSubtitle.setText("Final Exit & Slot Release Receipt");
        } else {
            tvReceiptTitle.setText("Booking Confirmed!");
            tvReceiptSubtitle.setText("Official SmartPark Digital Receipt");
        }

        tvReceiptBookingId.setText("Booking ID: " + booking.getBookingId());

        int durationHours = Constants.BOOKING_COMPLETED.equals(booking.getBookingStatus())
                ? booking.getActualDurationHours()
                : booking.getExpectedDurationHours();
        double amount = Constants.BOOKING_COMPLETED.equals(booking.getBookingStatus())
                ? booking.getFinalAmount()
                : booking.getEstimatedAmount();

        StringBuilder details = new StringBuilder();
        details.append("Driver: ").append(booking.getUserName()).append("\n")
                .append("Slot Number: ").append(booking.getSlotNumber()).append("\n")
                .append("Vehicle Number: ").append(booking.getVehicleNumber()).append("\n")
                .append("Vehicle Type: ").append(booking.getVehicleType()).append("\n")
                .append("Entry Time: ").append(booking.getBookingDate()).append("\n");
        if (booking.getEndTimeMillis() > 0) {
            details.append("Exit Time: ").append(DateTimeUtils.formatDateTime(booking.getEndTimeMillis())).append("\n");
        }
        details.append("Duration: ").append(durationHours).append(" hour(s)\n")
                .append("Rate: ").append(DateTimeUtils.formatCurrency(booking.getHourlyRate())).append(" / hr\n")
                .append("Booking Status: ").append(booking.getBookingStatus()).append("\n")
                .append("Payment Method: ").append(booking.getPaymentMethod()).append("\n")
                .append("Payment Status: ").append(booking.getPaymentStatus());
        if (booking.getPaymentReference() != null && !booking.getPaymentReference().isEmpty()) {
            details.append("\nReference: ").append(booking.getPaymentReference());
        }

        tvReceiptDetails.setText(details.toString());
        tvReceiptAmount.setText(DateTimeUtils.formatCurrency(amount));

        if (sessionManager.isAdmin()) {
            btnViewMyBookings.setText("Back to Admin Dashboard");
            btnViewMyBookings.setOnClickListener(v -> finish());
            btnBackHome.setVisibility(android.view.View.GONE);
        } else {
            btnViewMyBookings.setOnClickListener(v -> {
                startActivity(new Intent(this, MyBookingsActivity.class));
                finish();
            });
            btnBackHome.setOnClickListener(v -> {
                Intent home = new Intent(this, HomeActivity.class);
                home.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(home);
                finish();
            });
        }
    }
}
