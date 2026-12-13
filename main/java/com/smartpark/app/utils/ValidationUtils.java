package com.smartpark.app.utils;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Input validation helper for login, registration, vehicle numbers, and slot creation.
 * Uses pure Java regex so validation logic works seamlessly on Android and in JVM unit tests.
 */
public final class ValidationUtils {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private ValidationUtils() {
    }

    public static boolean isValidName(String name) {
        return name != null && name.trim().length() >= 2;
    }

    public static boolean isValidEmail(String email) {
        return email != null && !email.trim().isEmpty() && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    public static boolean isValidPhone(String phone) {
        if (phone == null) {
            return false;
        }
        String digits = phone.replaceAll("[^0-9]", "");
        return digits.length() >= 10 && digits.length() <= 13;
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public static boolean isValidVehicleNumber(String vehicleNumber) {
        if (vehicleNumber == null) {
            return false;
        }
        String cleaned = vehicleNumber.trim().toUpperCase(Locale.ROOT);
        return cleaned.length() >= 4 && cleaned.matches("^[A-Z0-9\\- ]+$");
    }

    public static String normalizeVehicleNumber(String vehicleNumber) {
        if (vehicleNumber == null) {
            return "";
        }
        return vehicleNumber.trim().toUpperCase(Locale.ROOT);
    }
}
