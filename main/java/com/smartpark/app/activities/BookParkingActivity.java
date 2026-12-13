package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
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
import com.smartpark.app.model.ParkingSlot;
import com.smartpark.app.services.BookingManager;
import com.smartpark.app.services.ParkingManager;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;
import com.smartpark.app.utils.SessionManager;
import com.smartpark.app.utils.ValidationUtils;

/**
 * Collects vehicle details and expected duration for an available slot, displays live charges,
 * and performs an atomic booking that prevents simultaneous double-booking.
 */
public class BookParkingActivity extends AppCompatActivity {

    private TextView tvSelectedSlotNumber;
    private TextView tvSelectedSlotMeta;
    private TextInputLayout tilVehicleNumber;
    private TextInputEditText etVehicleNumber;
    private RadioGroup rgVehicleType;
    private RadioButton rbTwoWheeler;
    private RadioButton rbFourWheeler;
    private TextView tvDurationHours;
    private TextView tvEstimatedCharge;

    private ParkingManager parkingManager;
    private BookingManager bookingManager;
    private SessionManager sessionManager;

    private ParkingSlot selectedSlot;
    private int durationHours = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_parking);

        parkingManager = new ParkingManager(this);
        bookingManager = new BookingManager(this);
        sessionManager = new SessionManager(this);

        String slotId = getIntent().getStringExtra(Constants.EXTRA_SLOT_ID);
        selectedSlot = slotId == null ? null : parkingManager.getSlotById(slotId);
        if (selectedSlot == null || !selectedSlot.isAvailable()) {
            Toast.makeText(this, "Selected slot is no longer available", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvSelectedSlotNumber = findViewById(R.id.tvSelectedSlotNumber);
        tvSelectedSlotMeta = findViewById(R.id.tvSelectedSlotMeta);
        tilVehicleNumber = findViewById(R.id.tilVehicleNumber);
        etVehicleNumber = findViewById(R.id.etVehicleNumber);
        rgVehicleType = findViewById(R.id.rgVehicleType);
        rbTwoWheeler = findViewById(R.id.rbTwoWheeler);
        rbFourWheeler = findViewById(R.id.rbFourWheeler);
        tvDurationHours = findViewById(R.id.tvDurationHours);
        tvEstimatedCharge = findViewById(R.id.tvEstimatedCharge);

        ImageButton btnBack = findViewById(R.id.btnBack);
        MaterialButton btnDecreaseHours = findViewById(R.id.btnDecreaseHours);
        MaterialButton btnIncreaseHours = findViewById(R.id.btnIncreaseHours);
        MaterialButton btnConfirmBooking = findViewById(R.id.btnConfirmBooking);

        btnBack.setOnClickListener(v -> finish());

        tvSelectedSlotNumber.setText("Slot " + selectedSlot.getSlotNumber());
        tvSelectedSlotMeta.setText(
                selectedSlot.getParkingType()
                        + "  •  " + DateTimeUtils.formatCurrency(selectedSlot.getHourlyRate()) + " / hr"
                        + "  •  " + selectedSlot.getStatus()
        );

        if (Constants.TYPE_TWO_WHEELER.equalsIgnoreCase(selectedSlot.getParkingType())) {
            rbTwoWheeler.setChecked(true);
        } else {
            rbFourWheeler.setChecked(true);
        }

        updateDurationAndEstimate();

        btnDecreaseHours.setOnClickListener(v -> {
            if (durationHours > 1) {
                durationHours--;
                updateDurationAndEstimate();
            }
        });

        btnIncreaseHours.setOnClickListener(v -> {
            if (durationHours < 24) {
                durationHours++;
                updateDurationAndEstimate();
            }
        });

        btnConfirmBooking.setOnClickListener(v -> confirmBooking());
    }

    private void updateDurationAndEstimate() {
        tvDurationHours.setText(durationHours + (durationHours == 1 ? " Hour" : " Hours"));
        double estimate = BookingManager.calculateEstimatedCharge(selectedSlot.getHourlyRate(), durationHours);
        tvEstimatedCharge.setText(DateTimeUtils.formatCurrency(estimate));
    }

    private void confirmBooking() {
        tilVehicleNumber.setError(null);
        String vehicleNumber = etVehicleNumber.getText() == null ? "" : etVehicleNumber.getText().toString().trim();

        if (!ValidationUtils.isValidVehicleNumber(vehicleNumber)) {
            tilVehicleNumber.setError("Enter a valid registration number (e.g. MH12AB1234)");
            return;
        }

        String chosenVehicleType = rbTwoWheeler.isChecked()
                ? Constants.TYPE_TWO_WHEELER
                : Constants.TYPE_FOUR_WHEELER;

        if (!chosenVehicleType.equalsIgnoreCase(selectedSlot.getParkingType())) {
            Toast.makeText(
                    this,
                    "This slot is reserved for " + selectedSlot.getParkingType() + " vehicles.",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }

        Booking booking = bookingManager.bookSlot(
                sessionManager.getUserId(),
                sessionManager.getUserName(),
                selectedSlot.getSlotId(),
                vehicleNumber,
                chosenVehicleType,
                durationHours
        );

        if (booking == null) {
            new AlertDialog.Builder(this)
                    .setTitle("Slot Unavailable")
                    .setMessage("This slot was just booked by another user. Please choose another available slot.")
                    .setPositiveButton("Choose Another", (d, w) -> finish())
                    .show();
            return;
        }

        Intent intent = new Intent(this, PaymentActivity.class);
        intent.putExtra(Constants.EXTRA_BOOKING_ID, booking.getBookingId());
        startActivity(intent);
        finish();
    }
}
