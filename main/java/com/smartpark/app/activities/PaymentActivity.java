package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.smartpark.app.R;
import com.smartpark.app.model.Booking;
import com.smartpark.app.model.CashPayment;
import com.smartpark.app.model.Payment;
import com.smartpark.app.model.UpiPayment;
import com.smartpark.app.services.BookingManager;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;

/**
 * Simulated Payment Screen demonstrating Polymorphism via Payment -> UpiPayment / CashPayment.
 * Academic simulation only; no real financial credentials are collected or processed.
 */
public class PaymentActivity extends AppCompatActivity {

    private BookingManager bookingManager;
    private Booking booking;

    private RadioButton rbUpi;
    private TextInputLayout tilUpiId;
    private TextInputEditText etUpiId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        bookingManager = new BookingManager(this);
        String bookingId = getIntent().getStringExtra(Constants.EXTRA_BOOKING_ID);
        booking = bookingId == null ? null : bookingManager.getBookingById(bookingId);
        if (booking == null) {
            Toast.makeText(this, "Booking not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        ImageButton btnBack = findViewById(R.id.btnBack);
        TextView tvSummary = findViewById(R.id.tvPaymentBookingSummary);
        TextView tvPayableAmount = findViewById(R.id.tvPayableAmount);
        RadioGroup rgPaymentMethod = findViewById(R.id.rgPaymentMethod);
        rbUpi = findViewById(R.id.rbUpi);
        tilUpiId = findViewById(R.id.tilUpiId);
        etUpiId = findViewById(R.id.etUpiId);
        MaterialButton btnPayNow = findViewById(R.id.btnPayNow);

        btnBack.setOnClickListener(v -> handleExitWithoutPayment());

        tvSummary.setText(
                "Booking ID: " + booking.getBookingId()
                        + "\nSlot Number: " + booking.getSlotNumber()
                        + "\nVehicle: " + booking.getVehicleNumber() + " (" + booking.getVehicleType() + ")"
                        + "\nDuration: " + booking.getExpectedDurationHours() + " hr(s)"
        );
        tvPayableAmount.setText(DateTimeUtils.formatCurrency(booking.getEstimatedAmount()));

        rgPaymentMethod.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbUpi) {
                tilUpiId.setVisibility(View.VISIBLE);
                btnPayNow.setText("Confirm Simulated UPI Payment");
            } else {
                tilUpiId.setVisibility(View.GONE);
                btnPayNow.setText("Confirm Cash at Counter");
            }
        });

        btnPayNow.setOnClickListener(v -> executeSimulatedPayment());
    }

    private void executeSimulatedPayment() {
        Payment payment;
        if (rbUpi.isChecked()) {
            String upiId = etUpiId.getText() == null ? "" : etUpiId.getText().toString().trim();
            if (upiId.isEmpty() || !upiId.contains("@")) {
                tilUpiId.setError("Enter a simulated UPI handle (e.g. demo@upi)");
                return;
            }
            tilUpiId.setError(null);
            payment = new UpiPayment(booking.getBookingId(), booking.getEstimatedAmount(), upiId);
        } else {
            payment = new CashPayment(booking.getBookingId(), booking.getEstimatedAmount());
        }

        boolean success = bookingManager.processBookingPayment(booking.getBookingId(), payment);
        if (!success) {
            Toast.makeText(this, "Could not complete simulated payment", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, payment.getReceiptSummary(), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, ReceiptActivity.class);
        intent.putExtra(Constants.EXTRA_BOOKING_ID, booking.getBookingId());
        intent.putExtra(Constants.EXTRA_IS_EXIT_RECEIPT, false);
        startActivity(intent);
        finish();
    }

    private void handleExitWithoutPayment() {
        new AlertDialog.Builder(this)
                .setTitle("Cancel Booking?")
                .setMessage("Payment is not yet confirmed. Cancel this booking and release the slot, or keep it reserved and pay later from My Bookings?")
                .setPositiveButton("Cancel Booking", (d, w) -> {
                    bookingManager.cancelBooking(booking.getBookingId());
                    Toast.makeText(this, "Booking cancelled and slot released", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("Keep Reserved", (d, w) -> finish())
                .show();
    }
}
