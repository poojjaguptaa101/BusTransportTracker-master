// UserDashboardActivity.java (User Dashboard) - Corrected Version
package com.example.bustransporttracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.List;

public class UserDashboardActivity extends AppCompatActivity {

    private TextInputEditText etFromLocation, etToLocation;
    private Button btnSearchBuses;
    private RecyclerView recyclerViewBuses;
    private BusAdapter busAdapter;
    private List<Bus> busList;
    private String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        userName = getIntent().getStringExtra("userName");
        if (userName == null) {
            userName = "User"; // Default fallback
        }

        initViews();
        setupToolbar();
        setupRecyclerView();
        setupListeners();
    }

    private void initViews() {
        try {
            etFromLocation = findViewById(R.id.etFromLocation);
            etToLocation = findViewById(R.id.etToLocation);
            btnSearchBuses = findViewById(R.id.btnSearchBuses);
            recyclerViewBuses = findViewById(R.id.recyclerViewBuses);
        } catch (Exception e) {
            Toast.makeText(this, "Error initializing views: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void setupToolbar() {
        try {
            Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setTitle("Welcome, " + userName);
                }
            }
        } catch (Exception e) {
            // If toolbar setup fails, continue without it
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Welcome, " + userName);
            }
        }
    }

    private void setupRecyclerView() {
        try {
            busList = new ArrayList<>();
            busAdapter = new BusAdapter(busList, new BusAdapter.OnBusClickListener() {
                @Override
                public void onBuyTicketClick(Bus bus) {
                    Intent intent = new Intent(UserDashboardActivity.this, PaymentActivity.class);
                    intent.putExtra("busNumber", bus.getBusNumber());
                    intent.putExtra("route", bus.getRoute());
                    intent.putExtra("fare", bus.getFare());
                    startActivity(intent);
                }
            });

            if (recyclerViewBuses != null) {
                recyclerViewBuses.setLayoutManager(new LinearLayoutManager(this));
                recyclerViewBuses.setAdapter(busAdapter);
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error setting up bus list: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void setupListeners() {
        if (btnSearchBuses != null) {
            btnSearchBuses.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    searchForBuses();
                }
            });
        }
    }

    private void searchForBuses() {
        try {
            String fromLocation = "";
            String toLocation = "";

            if (etFromLocation != null && etFromLocation.getText() != null) {
                fromLocation = etFromLocation.getText().toString().trim();
            }

            if (etToLocation != null && etToLocation.getText() != null) {
                toLocation = etToLocation.getText().toString().trim();
            }

            if (fromLocation.isEmpty() || toLocation.isEmpty()) {
                Toast.makeText(UserDashboardActivity.this, "Please enter both locations", Toast.LENGTH_SHORT).show();
                return;
            }

            searchBuses(fromLocation, toLocation);
        } catch (Exception e) {
            Toast.makeText(this, "Error searching buses: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void searchBuses(String from, String to) {
        try {
            // Mock data - in real app, this would come from API
            if (busList != null) {
                busList.clear();
                busList.add(new Bus("101", from + " → " + to, 25, "5 mins"));
                busList.add(new Bus("205", from + " → " + to, 30, "12 mins"));
                busList.add(new Bus("A7", from + " → " + to, 22, "8 mins"));
                busList.add(new Bus("B12", from + " → " + to, 35, "15 mins"));

                if (busAdapter != null) {
                    busAdapter.notifyDataSetChanged();
                }
                Toast.makeText(this, "Found " + busList.size() + " buses", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error loading bus data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Clean up resources
        if (busList != null) {
            busList.clear();
        }
    }
}