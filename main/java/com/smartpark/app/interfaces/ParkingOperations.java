package com.smartpark.app.interfaces;

import com.smartpark.app.model.ParkingSlot;
import java.util.List;

/**
 * Abstraction: Defines core parking slot operations without exposing database implementation details.
 */
public interface ParkingOperations {
    List<ParkingSlot> getAllSlots();

    List<ParkingSlot> getAvailableSlots();

    ParkingSlot getSlotById(String slotId);

    boolean addSlot(ParkingSlot slot);

    boolean removeSlot(String slotId);

    boolean updateSlotStatus(String slotId, String newStatus);

    int getTotalSlotCount();

    int getSlotCountByStatus(String status);
}
