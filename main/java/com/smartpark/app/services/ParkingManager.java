package com.smartpark.app.services;

import android.content.Context;

import com.smartpark.app.database.DatabaseHelper;
import com.smartpark.app.interfaces.ParkingOperations;
import com.smartpark.app.model.ParkingSlot;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Service implementing ParkingOperations interface (Abstraction) for slot inventory and availability stats.
 */
public class ParkingManager implements ParkingOperations {

    private final DatabaseHelper dbHelper;

    public ParkingManager(Context context) {
        this.dbHelper = DatabaseHelper.getInstance(context);
    }

    @Override
    public List<ParkingSlot> getAllSlots() {
        return dbHelper.getAllSlots();
    }

    @Override
    public List<ParkingSlot> getAvailableSlots() {
        return dbHelper.getAvailableSlots();
    }

    public List<ParkingSlot> getFilteredSlots(String filter) {
        List<ParkingSlot> all = getAllSlots();
        if (filter == null || "ALL".equalsIgnoreCase(filter)) {
            return all;
        }
        List<ParkingSlot> filtered = new ArrayList<>();
        for (ParkingSlot slot : all) {
            if (Constants.SLOT_AVAILABLE.equalsIgnoreCase(filter) && slot.isAvailable()) {
                filtered.add(slot);
            } else if (Constants.TYPE_TWO_WHEELER.equalsIgnoreCase(filter)
                    && Constants.TYPE_TWO_WHEELER.equalsIgnoreCase(slot.getParkingType())) {
                filtered.add(slot);
            } else if (Constants.TYPE_FOUR_WHEELER.equalsIgnoreCase(filter)
                    && Constants.TYPE_FOUR_WHEELER.equalsIgnoreCase(slot.getParkingType())) {
                filtered.add(slot);
            }
        }
        return filtered;
    }

    @Override
    public ParkingSlot getSlotById(String slotId) {
        return dbHelper.getSlotById(slotId);
    }

    @Override
    public boolean addSlot(ParkingSlot slot) {
        if (slot == null || slot.getSlotNumber() == null || slot.getSlotNumber().trim().isEmpty()) {
            return false;
        }
        return dbHelper.addSlot(slot);
    }

    public boolean createAndAddSlot(String slotNumber, String parkingType) {
        double rate = Constants.TYPE_TWO_WHEELER.equalsIgnoreCase(parkingType)
                ? Constants.RATE_TWO_WHEELER
                : Constants.RATE_FOUR_WHEELER;
        ParkingSlot slot = new ParkingSlot(
                DateTimeUtils.generateUniqueId("SLOT"),
                slotNumber.trim().toUpperCase(Locale.ROOT),
                parkingType,
                Constants.SLOT_AVAILABLE,
                rate
        );
        return addSlot(slot);
    }

    @Override
    public boolean removeSlot(String slotId) {
        return dbHelper.removeSlot(slotId);
    }

    @Override
    public boolean updateSlotStatus(String slotId, String newStatus) {
        return dbHelper.updateSlotStatus(slotId, newStatus);
    }

    @Override
    public int getTotalSlotCount() {
        return dbHelper.getTotalSlotCount();
    }

    @Override
    public int getSlotCountByStatus(String status) {
        return dbHelper.getSlotCountByStatus(status);
    }
}
