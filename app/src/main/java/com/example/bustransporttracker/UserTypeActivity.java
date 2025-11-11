package com.example.bustransporttracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

public class UserTypeActivity extends AppCompatActivity {

    private CardView cardUser, cardDriver;
    private String userName;
    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "BusTrackerPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_type);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        userName = getIntent().getStringExtra("userName");

        initViews();
        setupToolbar();
        setupListeners();
    }

    private void initViews() {
        cardUser = findViewById(R.id.cardUser);
        cardDriver = findViewById(R.id.cardDriver);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbarUserType);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Welcome, " + userName);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            showLogoutDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes", (dialog, which) -> logout())
                .setNegativeButton("No", null)
                .show();
    }

    private void logout() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("isLoggedIn", false);
        editor.apply();

        Intent intent = new Intent(UserTypeActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void setupListeners() {
        cardUser.setOnClickListener(v -> {
            Intent intent = new Intent(UserTypeActivity.this, UserDashboardActivity.class);
            intent.putExtra("userName", userName);
            startActivity(intent);
        });

        cardDriver.setOnClickListener(v -> {
            Intent intent = new Intent(UserTypeActivity.this, DriverDashboardActivity.class);
            intent.putExtra("userName", userName);
            startActivity(intent);
        });
    }
}
