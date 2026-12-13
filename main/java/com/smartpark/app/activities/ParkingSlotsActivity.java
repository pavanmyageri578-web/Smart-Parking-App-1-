package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.smartpark.app.R;
import com.smartpark.app.adapter.ParkingSlotAdapter;
import com.smartpark.app.model.ParkingSlot;
import com.smartpark.app.services.ParkingManager;
import com.smartpark.app.utils.Constants;

/**
 * Displays all parking slots with color-coded availability and vehicle-type filters.
 */
public class ParkingSlotsActivity extends AppCompatActivity implements ParkingSlotAdapter.OnSlotClickListener {

    private ParkingManager parkingManager;
    private ParkingSlotAdapter adapter;
    private String currentFilter = "ALL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_parking_slots);

        parkingManager = new ParkingManager(this);

        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        RecyclerView rvSlots = findViewById(R.id.rvSlots);
        rvSlots.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new ParkingSlotAdapter(false, this);
        rvSlots.setAdapter(adapter);

        ChipGroup chipGroup = findViewById(R.id.chipGroupFilters);
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                currentFilter = "ALL";
            } else {
                int id = checkedIds.get(0);
                if (id == R.id.chipAvailable) {
                    currentFilter = Constants.SLOT_AVAILABLE;
                } else if (id == R.id.chipTwoWheeler) {
                    currentFilter = Constants.TYPE_TWO_WHEELER;
                } else if (id == R.id.chipFourWheeler) {
                    currentFilter = Constants.TYPE_FOUR_WHEELER;
                } else {
                    currentFilter = "ALL";
                }
            }
            loadSlots();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSlots();
    }

    private void loadSlots() {
        adapter.setSlots(parkingManager.getFilteredSlots(currentFilter));
    }

    @Override
    public void onSlotClick(ParkingSlot slot) {
        if (!slot.isAvailable()) {
            Toast.makeText(
                    this,
                    "Slot " + slot.getSlotNumber() + " is currently " + slot.getStatus() + ". Please select an available green slot.",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }
        Intent intent = new Intent(this, BookParkingActivity.class);
        intent.putExtra(Constants.EXTRA_SLOT_ID, slot.getSlotId());
        startActivity(intent);
    }

    @Override
    public void onRemoveSlotClick(ParkingSlot slot) {
        // Customer mode does not allow slot removal
    }
}
