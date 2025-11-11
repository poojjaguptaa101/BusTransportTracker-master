// PaymentActivity.java (Payment Screen) - Corrected Version
package com.example.bustransporttracker;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class PaymentActivity extends AppCompatActivity {

    private TextView tvTicketBusNumber, tvTicketRoute, tvTicketFare;
    private RadioGroup radioGroupPayment;
    private Button btnProceedPayment;

    private String busNumber, route;
    private int fare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        getIntentData();
        initViews();
        setupToolbar();
        populateTicketDetails();
        setupListeners();
    }

    private void getIntentData() {
        try {
            busNumber = getIntent().getStringExtra("busNumber");
            route = getIntent().getStringExtra("route");
            fare = getIntent().getIntExtra("fare", 0);

            // Fallback values if data is missing
            if (busNumber == null) busNumber = "Unknown";
            if (route == null) route = "Unknown Route";
        } catch (Exception e) {
            Toast.makeText(this, "Error loading ticket data", Toast.LENGTH_SHORT).show();
            busNumber = "Unknown";
            route = "Unknown Route";
            fare = 0;
        }
    }

    private void initViews() {
        try {
            tvTicketBusNumber = findViewById(R.id.tvTicketBusNumber);
            tvTicketRoute = findViewById(R.id.tvTicketRoute);
            tvTicketFare = findViewById(R.id.tvTicketFare);
            radioGroupPayment = findViewById(R.id.radioGroupPayment);
            btnProceedPayment = findViewById(R.id.btnProceedPayment);
        } catch (Exception e) {
            Toast.makeText(this, "Error initializing payment screen: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void setupToolbar() {
        try {
            Toolbar toolbar = findViewById(R.id.toolbarPayment);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setTitle("Payment");
                    getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                }
            }
        } catch (Exception e) {
            // Continue without toolbar if it fails
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Payment");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }
    }

    private void populateTicketDetails() {
        try {
            if (tvTicketBusNumber != null) {
                tvTicketBusNumber.setText("Bus: #" + busNumber);
            }
            if (tvTicketRoute != null) {
                tvTicketRoute.setText("Route: " + route);
            }
            if (tvTicketFare != null) {
                tvTicketFare.setText("Fare: ₹" + fare);
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error displaying ticket details", Toast.LENGTH_SHORT).show();
        }
    }

    private void setupListeners() {
        if (btnProceedPayment != null) {
            btnProceedPayment.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    processPayment();
                }
            });
        }
    }

    private void processPayment() {
        try {
            String paymentMethod = getSelectedPaymentMethod();

            if (paymentMethod.isEmpty()) {
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
                return;
            }

            // Mock payment processing
            Toast.makeText(this, "Processing payment via " + paymentMethod + "...", Toast.LENGTH_SHORT).show();

            // Disable button and change text
            if (btnProceedPayment != null) {
                btnProceedPayment.setText("Processing...");
                btnProceedPayment.setEnabled(false);
            }

            // Simulate payment success after 2 seconds
            if (btnProceedPayment != null) {
                btnProceedPayment.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(PaymentActivity.this, "Payment Successful! Ticket booked for Bus #" + busNumber, Toast.LENGTH_LONG).show();
                        finish();
                    }
                }, 2000);
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error processing payment: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private String getSelectedPaymentMethod() {
        try {
            if (radioGroupPayment == null) {
                return "UPI"; // Default fallback
            }

            int selectedPaymentId = radioGroupPayment.getCheckedRadioButtonId();

            if (selectedPaymentId == R.id.radioUPI) {
                return "UPI";
            } else if (selectedPaymentId == R.id.radioCard) {
                return "Card";
            } else if (selectedPaymentId == R.id.radioWallet) {
                return "Wallet";
            } else {
                return "UPI"; // Default if nothing selected
            }
        } catch (Exception e) {
            return "UPI"; // Default fallback
        }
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
    protected void onDestroy() {
        super.onDestroy();
        // Clean up any pending operations
        if (btnProceedPayment != null) {
            btnProceedPayment.removeCallbacks(null);
        }
    }
}