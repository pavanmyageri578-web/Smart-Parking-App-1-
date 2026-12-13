package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;
import com.smartpark.app.R;
import com.smartpark.app.database.DatabaseHelper;
import com.smartpark.app.model.User;
import com.smartpark.app.services.ParkingManager;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.SessionManager;

/**
 * Customer Home Dashboard displaying live slot statistics and quick navigation actions.
 */
public class HomeActivity extends AppCompatActivity {

    private TextView tvGreeting;
    private TextView tvDashboardSubtitle;
    private TextView tvTotalSlots;
    private TextView tvAvailableSlots;
    private TextView tvOccupiedSlots;
    private TextView tvReservedSlots;

    private SessionManager sessionManager;
    private ParkingManager parkingManager;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        sessionManager = new SessionManager(this);
        parkingManager = new ParkingManager(this);
        dbHelper = DatabaseHelper.getInstance(this);

        if (!sessionManager.isLoggedIn()) {
            redirectToLogin();
            return;
        }

        tvGreeting = findViewById(R.id.tvGreeting);
        tvDashboardSubtitle = findViewById(R.id.tvDashboardSubtitle);
        tvTotalSlots = findViewById(R.id.tvTotalSlots);
        tvAvailableSlots = findViewById(R.id.tvAvailableSlots);
        tvOccupiedSlots = findViewById(R.id.tvOccupiedSlots);
        tvReservedSlots = findViewById(R.id.tvReservedSlots);

        ImageButton btnProfile = findViewById(R.id.btnProfile);
        ImageButton btnLogout = findViewById(R.id.btnLogout);
        MaterialCardView cardBookParking = findViewById(R.id.cardBookParking);
        MaterialCardView cardMyBookings = findViewById(R.id.cardMyBookings);
        MaterialCardView cardParkingHistory = findViewById(R.id.cardParkingHistory);

        btnProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        btnLogout.setOnClickListener(v -> confirmLogout());

        cardBookParking.setOnClickListener(v -> startActivity(new Intent(this, ParkingSlotsActivity.class)));
        cardMyBookings.setOnClickListener(v -> startActivity(new Intent(this, MyBookingsActivity.class)));
        cardParkingHistory.setOnClickListener(v -> startActivity(new Intent(this, ParkingHistoryActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshDashboard();
    }

    private void refreshDashboard() {
        User currentUser = dbHelper.getUserById(sessionManager.getUserId());
        String displayName = currentUser != null ? currentUser.getName() : sessionManager.getUserName();
        tvGreeting.setText("Hello, " + displayName);
        if (currentUser != null) {
            tvDashboardSubtitle.setText(currentUser.getDashboardTitle());
        }

        int total = parkingManager.getTotalSlotCount();
        int available = parkingManager.getSlotCountByStatus(Constants.SLOT_AVAILABLE);
        int occupied = parkingManager.getSlotCountByStatus(Constants.SLOT_OCCUPIED);
        int reserved = parkingManager.getSlotCountByStatus(Constants.SLOT_RESERVED);

        tvTotalSlots.setText(String.valueOf(total));
        tvAvailableSlots.setText(String.valueOf(available));
        tvOccupiedSlots.setText(String.valueOf(occupied));
        tvReservedSlots.setText(String.valueOf(reserved));
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Sign Out")
                .setMessage("Are you sure you want to log out of SmartPark?")
                .setPositiveButton("Sign Out", (d, w) -> {
                    sessionManager.logout();
                    redirectToLogin();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void redirectToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
