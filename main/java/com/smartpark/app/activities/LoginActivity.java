package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.smartpark.app.R;
import com.smartpark.app.database.DatabaseHelper;
import com.smartpark.app.model.User;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.SessionManager;
import com.smartpark.app.utils.ValidationUtils;

/**
 * Handles Customer and Admin authentication with input validation and role-based routing.
 */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail;
    private TextInputLayout tilPassword;
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;

    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = DatabaseHelper.getInstance(this);
        sessionManager = new SessionManager(this);

        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        MaterialButton btnLogin = findViewById(R.id.btnLogin);
        TextView tvGoToRegister = findViewById(R.id.tvGoToRegister);
        MaterialButton btnFillDemoUser = findViewById(R.id.btnFillDemoUser);
        MaterialButton btnFillDemoAdmin = findViewById(R.id.btnFillDemoAdmin);

        btnLogin.setOnClickListener(v -> attemptLogin());
        tvGoToRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));

        btnFillDemoUser.setOnClickListener(v -> {
            etEmail.setText(Constants.DEFAULT_USER_EMAIL);
            etPassword.setText(Constants.DEFAULT_USER_PASS);
            tilEmail.setError(null);
            tilPassword.setError(null);
        });

        btnFillDemoAdmin.setOnClickListener(v -> {
            etEmail.setText(Constants.DEFAULT_ADMIN_EMAIL);
            etPassword.setText(Constants.DEFAULT_ADMIN_PASS);
            tilEmail.setError(null);
            tilPassword.setError(null);
        });
    }

    private void attemptLogin() {
        tilEmail.setError(null);
        tilPassword.setError(null);

        String email = etEmail.getText() == null ? "" : etEmail.getText().toString().trim();
        String password = etPassword.getText() == null ? "" : etPassword.getText().toString();

        boolean valid = true;
        if (!ValidationUtils.isValidEmail(email)) {
            tilEmail.setError("Enter a valid email address");
            valid = false;
        }
        if (!ValidationUtils.isValidPassword(password)) {
            tilPassword.setError("Password must be at least 6 characters");
            valid = false;
        }
        if (!valid) {
            return;
        }

        User user = dbHelper.login(email, password);
        if (user == null) {
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
            return;
        }

        sessionManager.createLoginSession(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole()
        );

        Toast.makeText(this, "Welcome, " + user.getName(), Toast.LENGTH_SHORT).show();

        // Polymorphic check: Admin vs Customer routing
        Intent next = user.canManageSlots()
                ? new Intent(this, AdminDashboardActivity.class)
                : new Intent(this, HomeActivity.class);
        next.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(next);
        finish();
    }
}
