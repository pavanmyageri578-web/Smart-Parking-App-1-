package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.smartpark.app.R;
import com.smartpark.app.adapter.BookingAdapter;
import com.smartpark.app.adapter.ParkingSlotAdapter;
import com.smartpark.app.adapter.UserAdapter;
import com.smartpark.app.database.DatabaseHelper;
import com.smartpark.app.model.Booking;
import com.smartpark.app.model.ParkingSlot;
import com.smartpark.app.model.User;
import com.smartpark.app.services.BookingManager;
import com.smartpark.app.services.ParkingManager;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.SessionManager;

/**
 * Admin Dashboard allowing administrators to monitor live slot availability, add/remove slots,
 * inspect all bookings/history, and view all registered users.
 */
public class AdminDashboardActivity extends AppCompatActivity {

    private enum Tab {
        SLOTS, BOOKINGS, USERS
    }

    private TextView tvAdminTitle;
    private TextView tvAdminTotalSlots;
    private TextView tvAdminAvailSlots;
    private TextView tvAdminOccSlots;
    private TextView tvAdminTotalUsers;

    private MaterialButton btnTabSlots;
    private MaterialButton btnTabBookings;
    private MaterialButton btnTabUsers;
    private MaterialButton btnAddSlot;
    private RecyclerView rvAdminContent;

    private ParkingManager parkingManager;
    private BookingManager bookingManager;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    private ParkingSlotAdapter slotAdapter;
    private BookingAdapter bookingAdapter;
    private UserAdapter userAdapter;
    private Tab activeTab = Tab.SLOTS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        parkingManager = new ParkingManager(this);
        bookingManager = new BookingManager(this);
        dbHelper = DatabaseHelper.getInstance(this);
        sessionManager = new SessionManager(this);

        if (!sessionManager.isLoggedIn() || !sessionManager.isAdmin()) {
            redirectToLogin();
            return;
        }

        tvAdminTitle = findViewById(R.id.tvAdminTitle);
        tvAdminTotalSlots = findViewById(R.id.tvAdminTotalSlots);
        tvAdminAvailSlots = findViewById(R.id.tvAdminAvailSlots);
        tvAdminOccSlots = findViewById(R.id.tvAdminOccSlots);
        tvAdminTotalUsers = findViewById(R.id.tvAdminTotalUsers);

        btnTabSlots = findViewById(R.id.btnTabSlots);
        btnTabBookings = findViewById(R.id.btnTabBookings);
        btnTabUsers = findViewById(R.id.btnTabUsers);
        btnAddSlot = findViewById(R.id.btnAddSlot);
        rvAdminContent = findViewById(R.id.rvAdminContent);

        ImageButton btnAdminLogout = findViewById(R.id.btnAdminLogout);
        btnAdminLogout.setOnClickListener(v -> confirmLogout());

        User adminUser = dbHelper.getUserById(sessionManager.getUserId());
        if (adminUser != null) {
            tvAdminTitle.setText(adminUser.getDashboardTitle());
        }

        slotAdapter = new ParkingSlotAdapter(true, new ParkingSlotAdapter.OnSlotClickListener() {
            @Override
            public void onSlotClick(ParkingSlot slot) {
                Toast.makeText(
                        AdminDashboardActivity.this,
                        "Slot " + slot.getSlotNumber() + " (" + slot.getParkingType() + ") - " + slot.getStatus(),
                        Toast.LENGTH_SHORT
                ).show();
            }

            @Override
            public void onRemoveSlotClick(ParkingSlot slot) {
                confirmRemoveSlot(slot);
            }
        });

        bookingAdapter = new BookingAdapter(false, true, new BookingAdapter.OnBookingActionListener() {
            @Override
            public void onCancelBooking(Booking booking) {
            }

            @Override
            public void onExitParking(Booking booking) {
            }

            @Override
            public void onViewReceipt(Booking booking) {
                Intent intent = new Intent(AdminDashboardActivity.this, ReceiptActivity.class);
                intent.putExtra(Constants.EXTRA_BOOKING_ID, booking.getBookingId());
                intent.putExtra(Constants.EXTRA_IS_EXIT_RECEIPT, Constants.BOOKING_COMPLETED.equals(booking.getBookingStatus()));
                startActivity(intent);
            }
        });

        userAdapter = new UserAdapter();

        btnTabSlots.setOnClickListener(v -> switchTab(Tab.SLOTS));
        btnTabBookings.setOnClickListener(v -> switchTab(Tab.BOOKINGS));
        btnTabUsers.setOnClickListener(v -> switchTab(Tab.USERS));
        btnAddSlot.setOnClickListener(v -> showAddSlotDialog());
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshAll();
    }

    private void refreshAll() {
        int total = parkingManager.getTotalSlotCount();
        int avail = parkingManager.getSlotCountByStatus(Constants.SLOT_AVAILABLE);
        int occupied = parkingManager.getSlotCountByStatus(Constants.SLOT_OCCUPIED);
        int reserved = parkingManager.getSlotCountByStatus(Constants.SLOT_RESERVED);
        int users = dbHelper.getUserCount();

        tvAdminTotalSlots.setText(String.valueOf(total));
        tvAdminAvailSlots.setText(String.valueOf(avail));
        tvAdminOccSlots.setText(String.valueOf(occupied + reserved));
        tvAdminTotalUsers.setText(String.valueOf(users));

        switchTab(activeTab);
    }

    private void switchTab(Tab tab) {
        activeTab = tab;
        styleTabButton(btnTabSlots, tab == Tab.SLOTS);
        styleTabButton(btnTabBookings, tab == Tab.BOOKINGS);
        styleTabButton(btnTabUsers, tab == Tab.USERS);

        if (tab == Tab.SLOTS) {
            btnAddSlot.setVisibility(View.VISIBLE);
            rvAdminContent.setLayoutManager(new GridLayoutManager(this, 2));
            slotAdapter.setSlots(parkingManager.getAllSlots());
            rvAdminContent.setAdapter(slotAdapter);
        } else if (tab == Tab.BOOKINGS) {
            btnAddSlot.setVisibility(View.GONE);
            rvAdminContent.setLayoutManager(new LinearLayoutManager(this));
            bookingAdapter.setBookings(bookingManager.getAllBookings());
            rvAdminContent.setAdapter(bookingAdapter);
        } else {
            btnAddSlot.setVisibility(View.GONE);
            rvAdminContent.setLayoutManager(new LinearLayoutManager(this));
            userAdapter.setUsers(dbHelper.getAllUsers());
            rvAdminContent.setAdapter(userAdapter);
        }
    }

    private void styleTabButton(MaterialButton button, boolean selected) {
        if (selected) {
            button.setBackgroundColor(ContextCompat.getColor(this, R.color.navy_primary));
            button.setTextColor(ContextCompat.getColor(this, R.color.white));
        } else {
            button.setBackgroundColor(ContextCompat.getColor(this, R.color.white));
            button.setTextColor(ContextCompat.getColor(this, R.color.navy_primary));
        }
    }

    private void showAddSlotDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_slot, null);
        TextInputEditText etNewSlotNumber = dialogView.findViewById(R.id.etNewSlotNumber);
        RadioButton rbNewTwoWheeler = dialogView.findViewById(R.id.rbNewTwoWheeler);

        new AlertDialog.Builder(this)
                .setTitle("Add New Parking Slot")
                .setView(dialogView)
                .setPositiveButton("Add Slot", (dialog, which) -> {
                    String slotNum = etNewSlotNumber.getText() == null ? "" : etNewSlotNumber.getText().toString().trim();
                    if (slotNum.isEmpty()) {
                        Toast.makeText(this, "Slot number cannot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    String type = rbNewTwoWheeler.isChecked()
                            ? Constants.TYPE_TWO_WHEELER
                            : Constants.TYPE_FOUR_WHEELER;
                    boolean added = parkingManager.createAndAddSlot(slotNum, type);
                    if (added) {
                        Toast.makeText(this, "Slot " + slotNum.toUpperCase() + " added", Toast.LENGTH_SHORT).show();
                        refreshAll();
                    } else {
                        Toast.makeText(this, "Slot number already exists", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void confirmRemoveSlot(ParkingSlot slot) {
        new AlertDialog.Builder(this)
                .setTitle("Remove Slot " + slot.getSlotNumber() + "?")
                .setMessage("Are you sure you want to permanently remove this available slot?")
                .setPositiveButton("Remove", (d, w) -> {
                    boolean removed = parkingManager.removeSlot(slot.getSlotId());
                    if (removed) {
                        Toast.makeText(this, "Slot " + slot.getSlotNumber() + " removed", Toast.LENGTH_SHORT).show();
                        refreshAll();
                    } else {
                        Toast.makeText(this, "Only available slots can be removed", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Sign Out")
                .setMessage("Are you sure you want to log out of Admin Dashboard?")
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
