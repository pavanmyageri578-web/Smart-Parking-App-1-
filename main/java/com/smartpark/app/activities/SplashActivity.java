package com.smartpark.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AnimationUtils;

import androidx.appcompat.app.AppCompatActivity;

import com.smartpark.app.R;
import com.smartpark.app.database.DatabaseHelper;
import com.smartpark.app.utils.SessionManager;

/**
 * Displays SmartPark branding with a smooth fade-in animation, initializes Room seed data,
 * and routes to Login or Dashboard.
 */
public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY_MS = 1600L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        View logoCard = findViewById(R.id.cardLogo);
        View appName = findViewById(R.id.tvAppName);
        View tagline = findViewById(R.id.tvTagline);

        logoCard.setAlpha(0f);
        logoCard.setScaleX(0.8f);
        logoCard.setScaleY(0.8f);
        logoCard.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(700).start();

        appName.setAlpha(0f);
        appName.animate().alpha(1f).setStartDelay(250).setDuration(600).start();

        tagline.setAlpha(0f);
        tagline.animate().alpha(1f).setStartDelay(450).setDuration(600).start();

        // Ensure initial 20 parking slots and demo accounts exist in Room DB
        DatabaseHelper.getInstance(this);

        new Handler(Looper.getMainLooper()).postDelayed(this::navigateNext, SPLASH_DELAY_MS);
    }

    private void navigateNext() {
        SessionManager session = new SessionManager(this);
        Intent intent;
        if (session.isLoggedIn()) {
            intent = session.isAdmin()
                    ? new Intent(this, AdminDashboardActivity.class)
                    : new Intent(this, HomeActivity.class);
        } else {
            intent = new Intent(this, LoginActivity.class);
        }
        startActivity(intent);
        finish();
    }
}
