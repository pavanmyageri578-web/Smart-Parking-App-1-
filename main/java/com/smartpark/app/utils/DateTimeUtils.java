package com.smartpark.app.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/**
 * Helper methods for formatting timestamps, generating unique IDs, and calculating elapsed parking hours.
 */
public final class DateTimeUtils {

    private DateTimeUtils() {
    }

    public static String formatDateTime(long timeMillis) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());
        return sdf.format(new Date(timeMillis));
    }

    public static String getCurrentDateTimeFormatted() {
        return formatDateTime(System.currentTimeMillis());
    }

    public static String generateUniqueId(String prefix) {
        String shortUuid = UUID.randomUUID().toString().replace("-", "").substring(0, 6).toUpperCase(Locale.ROOT);
        return prefix + "-" + shortUuid;
    }

    /**
     * Calculates billable parking hours between entry and exit timestamps.
     * Minimum billing duration is 1 hour; partial hours round up.
     */
    public static int calculateBillableHours(long startMillis, long endMillis) {
        if (endMillis <= startMillis) {
            return 1;
        }
        long diffMillis = endMillis - startMillis;
        long oneHourMillis = 60L * 60L * 1000L;
        int hours = (int) Math.ceil((double) diffMillis / oneHourMillis);
        return Math.max(1, hours);
    }

    public static String formatCurrency(double amount) {
        return String.format(Locale.getDefault(), "₹%.2f", amount);
    }
}
