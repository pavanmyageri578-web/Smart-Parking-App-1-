package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.smartpark.app.R;
import com.smartpark.app.database.DatabaseHelper;
import com.smartpark.app.model.User;
import com.smartpark.app.utils.SessionManager;
import com.smartpark.app.utils.ValidationUtils;

import java.util.Locale;

/**
 * Displays and updates user profile details and allows signing out.
 */
public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileInitials;
    private TextView tvProfileEmail;
    private TextView tvProfileRoleDesc;
    private TextInputEditText etProfileName;
    private TextInputEditText etProfilePhone;

    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        dbHelper = DatabaseHelper.getInstance(this);
        sessionManager = new SessionManager(this);

        tvProfileInitials = findViewById(R.id.tvProfileInitials);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        tvProfileRoleDesc = findViewById(R.id.tvProfileRoleDesc);
        etProfileName = findViewById(R.id.etProfileName);
        etProfilePhone = findViewById(R.id.etProfilePhone);

        ImageButton btnBack = findViewById(R.id.btnBack);
        MaterialButton btnSaveProfile = findViewById(R.id.btnSaveProfile);
        MaterialButton btnLogoutProfile = findViewById(R.id.btnLogoutProfile);

        btnBack.setOnClickListener(v -> finish());
        btnSaveProfile.setOnClickListener(v -> saveProfile());
        btnLogoutProfile.setOnClickListener(v -> {
            sessionManager.logout();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        loadProfile();
    }

    private void loadProfile() {
        User user = dbHelper.getUserById(sessionManager.getUserId());
        if (user == null) {
            return;
        }
        String name = user.getName();
        tvProfileInitials.setText(name.isEmpty() ? "U" : name.substring(0, 1).toUpperCase(Locale.ROOT));
        tvProfileEmail.setText(user.getEmail());
        tvProfileRoleDesc.setText(user.getRoleDescription());
        etProfileName.setText(name);
        etProfilePhone.setText(user.getPhone());
    }

    private void saveProfile() {
        String name = etProfileName.getText() == null ? "" : etProfileName.getText().toString().trim();
        String phone = etProfilePhone.getText() == null ? "" : etProfilePhone.getText().toString().trim();

        if (!ValidationUtils.isValidName(name)) {
            etProfileName.setError("Enter a valid name");
            return;
        }
        if (!ValidationUtils.isValidPhone(phone)) {
            etProfilePhone.setError("Enter a valid 10-13 digit phone number");
            return;
        }

        boolean updated = dbHelper.updateUserProfile(sessionManager.getUserId(), name, phone);
        if (updated) {
            sessionManager.updateProfileInfo(name, phone);
            tvProfileInitials.setText(name.substring(0, 1).toUpperCase(Locale.ROOT));
            Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Could not update profile", Toast.LENGTH_SHORT).show();
        }
    }
}
