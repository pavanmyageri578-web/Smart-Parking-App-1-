package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.smartpark.app.R;
import com.smartpark.app.adapter.BookingAdapter;
import com.smartpark.app.model.Booking;
import com.smartpark.app.services.BookingManager;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.SessionManager;

import java.util.List;

/**
 * Shows active and reserved bookings, allowing users to cancel, complete payment, exit parking, or view receipts.
 */
public class MyBookingsActivity extends AppCompatActivity implements BookingAdapter.OnBookingActionListener {

    private BookingManager bookingManager;
    private SessionManager sessionManager;
    private BookingAdapter adapter;
    private RecyclerView rvMyBookings;
    private LinearLayout layoutEmptyBookings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        bookingManager = new BookingManager(this);
        sessionManager = new SessionManager(this);

        ImageButton btnBack = findViewById(R.id.btnBack);
        rvMyBookings = findViewById(R.id.rvMyBookings);
        layoutEmptyBookings = findViewById(R.id.layoutEmptyBookings);
        MaterialButton btnBookNowEmpty = findViewById(R.id.btnBookNowEmpty);

        btnBack.setOnClickListener(v -> finish());
        btnBookNowEmpty.setOnClickListener(v -> {
            startActivity(new Intent(this, ParkingSlotsActivity.class));
            finish();
        });

        rvMyBookings.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BookingAdapter(true, false, this);
        rvMyBookings.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBookings();
    }

    private void loadBookings() {
        List<Booking> active = bookingManager.getUserActiveBookings(sessionManager.getUserId());
        adapter.setBookings(active);
        if (active.isEmpty()) {
            rvMyBookings.setVisibility(View.GONE);
            layoutEmptyBookings.setVisibility(View.VISIBLE);
        } else {
            rvMyBookings.setVisibility(View.VISIBLE);
            layoutEmptyBookings.setVisibility(View.GONE);
        }
    }

    @Override
    public void onCancelBooking(Booking booking) {
        new AlertDialog.Builder(this)
                .setTitle("Cancel Booking " + booking.getBookingId() + "?")
                .setMessage("This will cancel your reservation for Slot " + booking.getSlotNumber() + " and make it available again.")
                .setPositiveButton("Yes, Cancel", (d, w) -> {
                    boolean cancelled = bookingManager.cancelBooking(booking.getBookingId());
                    if (cancelled) {
                        Toast.makeText(this, "Booking cancelled & slot released", Toast.LENGTH_SHORT).show();
                        loadBookings();
                    } else {
                        Toast.makeText(this, "Unable to cancel this booking", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Keep Booking", null)
                .show();
    }

    @Override
    public void onExitParking(Booking booking) {
        Intent intent = new Intent(this, ParkingExitActivity.class);
        intent.putExtra(Constants.EXTRA_BOOKING_ID, booking.getBookingId());
        startActivity(intent);
    }

    @Override
    public void onViewReceipt(Booking booking) {
        if ("Pending Selection".equals(booking.getPaymentMethod())) {
            Intent payIntent = new Intent(this, PaymentActivity.class);
            payIntent.putExtra(Constants.EXTRA_BOOKING_ID, booking.getBookingId());
            startActivity(payIntent);
            return;
        }
        Intent receiptIntent = new Intent(this, ReceiptActivity.class);
        receiptIntent.putExtra(Constants.EXTRA_BOOKING_ID, booking.getBookingId());
        receiptIntent.putExtra(Constants.EXTRA_IS_EXIT_RECEIPT, false);
        startActivity(receiptIntent);
    }
}
