package com.example.bustransporttracker;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.textfield.TextInputEditText;

public class DriverDashboardActivity extends AppCompatActivity {

    private TextInputEditText etDriverBusNumber, etDriverRoute;
    private Button btnStartTracking;
    private String userName;
    private boolean isTracking = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_dashboard);

        userName = getIntent().getStringExtra("userName");

        initViews();
        setupToolbar();
        setupListeners();
    }

    private void initViews() {
        etDriverBusNumber = findViewById(R.id.etDriverBusNumber);
        etDriverRoute = findViewById(R.id.etDriverRoute);
        btnStartTracking = findViewById(R.id.btnStartTracking);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbarDriver);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Driver: " + userName);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    private void setupListeners() {
        btnStartTracking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isTracking) {
                    startTracking();
                } else {
                    stopTracking();
                }
            }
        });
    }

    private void startTracking() {
        String busNumber = etDriverBusNumber.getText().toString().trim();
        String route = etDriverRoute.getText().toString().trim();

        if (busNumber.isEmpty()) {
            etDriverBusNumber.setError("Bus number is required");
            etDriverBusNumber.requestFocus();
            return;
        }

        if (route.isEmpty()) {
            etDriverRoute.setError("Route is required");
            etDriverRoute.requestFocus();
            return;
        }

        // In a real app, this would start GPS tracking and send location to server
        isTracking = true;
        btnStartTracking.setText("Stop Tracking");
        btnStartTracking.setBackgroundTintList(getResources().getColorStateList(android.R.color.holo_red_dark));

        etDriverBusNumber.setEnabled(false);
        etDriverRoute.setEnabled(false);

        Toast.makeText(this, "Started tracking Bus #" + busNumber, Toast.LENGTH_SHORT).show();
    }

    private void stopTracking() {
        isTracking = false;
        btnStartTracking.setText("Start Tracking");
        btnStartTracking.setBackgroundTintList(getResources().getColorStateList(android.R.color.holo_green_dark));

        etDriverBusNumber.setEnabled(true);
        etDriverRoute.setEnabled(true);

        Toast.makeText(this, "Stopped tracking", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        if (isTracking) {
            Toast.makeText(this, "Please stop tracking before exiting", Toast.LENGTH_SHORT).show();
        } else {
            super.onBackPressed();
        }
    }
}