package com.smartpark.app.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.smartpark.app.R;
import com.smartpark.app.model.Booking;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Displays bookings across My Bookings, Parking History, and Admin All Bookings screens.
 */
public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    public interface OnBookingActionListener {
        void onCancelBooking(Booking booking);

        void onExitParking(Booking booking);

        void onViewReceipt(Booking booking);
    }

    private final List<Booking> bookings = new ArrayList<>();
    private final boolean showActiveActions;
    private final boolean isAdminView;
    private final OnBookingActionListener listener;

    public BookingAdapter(boolean showActiveActions, boolean isAdminView, OnBookingActionListener listener) {
        this.showActiveActions = showActiveActions;
        this.isAdminView = isAdminView;
        this.listener = listener;
    }

    public void setBookings(List<Booking> newBookings) {
        bookings.clear();
        if (newBookings != null) {
            bookings.addAll(newBookings);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking b = bookings.get(position);
        Context context = holder.itemView.getContext();

        holder.tvBookingId.setText(b.getBookingId());
        holder.tvBookingStatus.setText(b.getBookingStatus());
        holder.tvBookingSlotVehicle.setText(
                "Slot " + b.getSlotNumber() + "  •  " + b.getVehicleNumber() + " (" + b.getVehicleType() + ")"
        );

        int displayHours = Constants.BOOKING_COMPLETED.equals(b.getBookingStatus())
                ? b.getActualDurationHours()
                : b.getExpectedDurationHours();
        double displayAmount = Constants.BOOKING_COMPLETED.equals(b.getBookingStatus())
                ? b.getFinalAmount()
                : b.getEstimatedAmount();

        StringBuilder meta = new StringBuilder();
        if (isAdminView) {
            meta.append("Customer: ").append(b.getUserName()).append("\n");
        }
        meta.append("Date: ").append(b.getBookingDate())
                .append("  •  Duration: ").append(displayHours).append(" hr(s)\n")
                .append("Amount: ").append(DateTimeUtils.formatCurrency(displayAmount))
                .append("  •  Payment: ").append(b.getPaymentMethod())
                .append(" (").append(b.getPaymentStatus()).append(")");
        holder.tvBookingMeta.setText(meta.toString());

        int bgColor;
        int textColor;
        if (Constants.BOOKING_ACTIVE.equals(b.getBookingStatus())) {
            bgColor = ContextCompat.getColor(context, R.color.status_available_bg);
            textColor = ContextCompat.getColor(context, R.color.status_available);
        } else if (Constants.BOOKING_RESERVED.equals(b.getBookingStatus())) {
            bgColor = ContextCompat.getColor(context, R.color.status_reserved_bg);
            textColor = ContextCompat.getColor(context, R.color.status_reserved);
        } else if (Constants.BOOKING_COMPLETED.equals(b.getBookingStatus())) {
            bgColor = ContextCompat.getColor(context, R.color.status_completed_bg);
            textColor = ContextCompat.getColor(context, R.color.status_completed);
        } else {
            bgColor = ContextCompat.getColor(context, R.color.status_occupied_bg);
            textColor = ContextCompat.getColor(context, R.color.status_occupied);
        }
        holder.tvBookingStatus.setBackgroundColor(bgColor);
        holder.tvBookingStatus.setTextColor(textColor);

        boolean canActOnBooking = showActiveActions
                && (Constants.BOOKING_ACTIVE.equals(b.getBookingStatus())
                || Constants.BOOKING_RESERVED.equals(b.getBookingStatus()));

        if (canActOnBooking) {
            holder.layoutBookingActions.setVisibility(View.VISIBLE);
            holder.btnViewReceiptItem.setVisibility(View.VISIBLE);
            holder.btnCancelBooking.setOnClickListener(v -> {
                if (listener != null) listener.onCancelBooking(b);
            });
            holder.btnExitParking.setOnClickListener(v -> {
                if (listener != null) listener.onExitParking(b);
            });
            holder.btnViewReceiptItem.setOnClickListener(v -> {
                if (listener != null) listener.onViewReceipt(b);
            });
        } else {
            holder.layoutBookingActions.setVisibility(View.GONE);
            holder.btnViewReceiptItem.setVisibility(View.VISIBLE);
            holder.btnViewReceiptItem.setOnClickListener(v -> {
                if (listener != null) listener.onViewReceipt(b);
            });
        }
    }

    @Override
    public int getItemCount() {
        return bookings.size();
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        final TextView tvBookingId;
        final TextView tvBookingStatus;
        final TextView tvBookingSlotVehicle;
        final TextView tvBookingMeta;
        final LinearLayout layoutBookingActions;
        final MaterialButton btnCancelBooking;
        final MaterialButton btnExitParking;
        final MaterialButton btnViewReceiptItem;

        BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBookingId = itemView.findViewById(R.id.tvBookingId);
            tvBookingStatus = itemView.findViewById(R.id.tvBookingStatus);
            tvBookingSlotVehicle = itemView.findViewById(R.id.tvBookingSlotVehicle);
            tvBookingMeta = itemView.findViewById(R.id.tvBookingMeta);
            layoutBookingActions = itemView.findViewById(R.id.layoutBookingActions);
            btnCancelBooking = itemView.findViewById(R.id.btnCancelBooking);
            btnExitParking = itemView.findViewById(R.id.btnExitParking);
            btnViewReceiptItem = itemView.findViewById(R.id.btnViewReceiptItem);
        }
    }
}
