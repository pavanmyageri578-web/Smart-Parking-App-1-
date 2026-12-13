package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.smartpark.app.R;
import com.smartpark.app.adapter.BookingAdapter;
import com.smartpark.app.model.Booking;
import com.smartpark.app.services.BookingManager;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.SessionManager;

import java.util.List;

/**
 * Displays completed and cancelled parking records for the logged-in customer.
 */
public class ParkingHistoryActivity extends AppCompatActivity implements BookingAdapter.OnBookingActionListener {

    private BookingManager bookingManager;
    private SessionManager sessionManager;
    private BookingAdapter adapter;
    private RecyclerView rvHistory;
    private TextView tvEmptyHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_parking_history);

        bookingManager = new BookingManager(this);
        sessionManager = new SessionManager(this);

        ImageButton btnBack = findViewById(R.id.btnBack);
        rvHistory = findViewById(R.id.rvHistory);
        tvEmptyHistory = findViewById(R.id.tvEmptyHistory);

        btnBack.setOnClickListener(v -> finish());

        rvHistory.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BookingAdapter(false, false, this);
        rvHistory.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Booking> history = bookingManager.getUserBookingHistory(sessionManager.getUserId());
        adapter.setBookings(history);
        if (history.isEmpty()) {
            rvHistory.setVisibility(View.GONE);
            tvEmptyHistory.setVisibility(View.VISIBLE);
        } else {
            rvHistory.setVisibility(View.VISIBLE);
            tvEmptyHistory.setVisibility(View.GONE);
        }
    }

    @Override
    public void onCancelBooking(Booking booking) {
        // Not applicable in history
    }

    @Override
    public void onExitParking(Booking booking) {
        // Not applicable in history
    }

    @Override
    public void onViewReceipt(Booking booking) {
        Intent intent = new Intent(this, ReceiptActivity.class);
        intent.putExtra(Constants.EXTRA_BOOKING_ID, booking.getBookingId());
        intent.putExtra(Constants.EXTRA_IS_EXIT_RECEIPT, Constants.BOOKING_COMPLETED.equals(booking.getBookingStatus()));
        startActivity(intent);
    }
}
