package com.smartpark.app.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.smartpark.app.R;
import com.smartpark.app.model.ParkingSlot;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Displays parking slots in a grid with color-coded statuses:
 * Green = Available, Red = Occupied, Orange = Reserved.
 */
public class ParkingSlotAdapter extends RecyclerView.Adapter<ParkingSlotAdapter.SlotViewHolder> {

    public interface OnSlotClickListener {
        void onSlotClick(ParkingSlot slot);

        void onRemoveSlotClick(ParkingSlot slot);
    }

    private final List<ParkingSlot> slots = new ArrayList<>();
    private final boolean isAdminMode;
    private final OnSlotClickListener listener;

    public ParkingSlotAdapter(boolean isAdminMode, OnSlotClickListener listener) {
        this.isAdminMode = isAdminMode;
        this.listener = listener;
    }

    public void setSlots(List<ParkingSlot> newSlots) {
        slots.clear();
        if (newSlots != null) {
            slots.addAll(newSlots);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SlotViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_parking_slot, parent, false);
        return new SlotViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SlotViewHolder holder, int position) {
        ParkingSlot slot = slots.get(position);
        Context context = holder.itemView.getContext();

        holder.tvSlotNumber.setText(slot.getSlotNumber());
        holder.tvParkingType.setText(slot.getParkingType());
        holder.tvHourlyRate.setText(DateTimeUtils.formatCurrency(slot.getHourlyRate()) + " / hr");
        holder.tvSlotStatus.setText(slot.getStatus());

        if (Constants.TYPE_TWO_WHEELER.equalsIgnoreCase(slot.getParkingType())) {
            holder.ivVehicleIcon.setImageResource(R.drawable.ic_bike);
        } else {
            holder.ivVehicleIcon.setImageResource(R.drawable.ic_car);
        }

        int strokeColor;
        int badgeBgColor;
        int badgeTextColor;

        if (slot.isAvailable()) {
            strokeColor = ContextCompat.getColor(context, R.color.status_available);
            badgeBgColor = ContextCompat.getColor(context, R.color.status_available_bg);
            badgeTextColor = ContextCompat.getColor(context, R.color.status_available);
        } else if (slot.isOccupied()) {
            strokeColor = ContextCompat.getColor(context, R.color.status_occupied);
            badgeBgColor = ContextCompat.getColor(context, R.color.status_occupied_bg);
            badgeTextColor = ContextCompat.getColor(context, R.color.status_occupied);
        } else {
            strokeColor = ContextCompat.getColor(context, R.color.status_reserved);
            badgeBgColor = ContextCompat.getColor(context, R.color.status_reserved_bg);
            badgeTextColor = ContextCompat.getColor(context, R.color.status_reserved);
        }

        holder.cardSlot.setStrokeColor(strokeColor);
        holder.tvSlotStatus.setBackgroundColor(badgeBgColor);
        holder.tvSlotStatus.setTextColor(badgeTextColor);

        if (isAdminMode && slot.isAvailable()) {
            holder.tvRemoveSlot.setVisibility(View.VISIBLE);
            holder.tvRemoveSlot.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onRemoveSlotClick(slot);
                }
            });
        } else {
            holder.tvRemoveSlot.setVisibility(View.GONE);
            holder.tvRemoveSlot.setOnClickListener(null);
        }

        holder.cardSlot.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSlotClick(slot);
            }
        });
    }

    @Override
    public int getItemCount() {
        return slots.size();
    }

    static class SlotViewHolder extends RecyclerView.ViewHolder {
        final MaterialCardView cardSlot;
        final ImageView ivVehicleIcon;
        final TextView tvSlotNumber;
        final TextView tvParkingType;
        final TextView tvHourlyRate;
        final TextView tvSlotStatus;
        final TextView tvRemoveSlot;

        SlotViewHolder(@NonNull View itemView) {
            super(itemView);
            cardSlot = itemView.findViewById(R.id.cardSlot);
            ivVehicleIcon = itemView.findViewById(R.id.ivVehicleIcon);
            tvSlotNumber = itemView.findViewById(R.id.tvSlotNumber);
            tvParkingType = itemView.findViewById(R.id.tvParkingType);
            tvHourlyRate = itemView.findViewById(R.id.tvHourlyRate);
            tvSlotStatus = itemView.findViewById(R.id.tvSlotStatus);
            tvRemoveSlot = itemView.findViewById(R.id.tvRemoveSlot);
        }
    }
}
