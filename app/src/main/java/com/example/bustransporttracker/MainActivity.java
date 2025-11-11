package com.example.bustransporttracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etName, etPhone, etEmail;
    private Button btnRegister;
    private TextView tvSignIn;
    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "BusTrackerPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        // If already logged in, go to UserTypeActivity
        if (isUserLoggedIn()) {
            navigateToUserType();
            return;
        }

        initViews();
        setupListeners();
    }

    private boolean isUserLoggedIn() {
        return sharedPreferences.getBoolean("isLoggedIn", false);
    }

    private void navigateToUserType() {
        String userName = sharedPreferences.getString("userName", "");
        Intent intent = new Intent(MainActivity.this, UserTypeActivity.class);
        intent.putExtra("userName", userName);
        startActivity(intent);
        finish();
    }

    private void initViews() {
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        btnRegister = findViewById(R.id.btnRegister);
        tvSignIn = findViewById(R.id.tvSignIn);
    }

    private void setupListeners() {
        btnRegister.setOnClickListener(v -> {
            if (validateInputs()) {
                registerUser();
            }
        });

        tvSignIn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SignInActivity.class);
            startActivity(intent);
        });
    }

    private boolean validateInputs() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError("Name is required");
            etName.requestFocus();
            return false;
        }

        if (phone.isEmpty() || phone.length() < 10) {
            etPhone.setError("Valid phone number is required");
            etPhone.requestFocus();
            return false;
        }

        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Valid email is required");
            etEmail.requestFocus();
            return false;
        }

        return true;
    }

    private void registerUser() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("userName", name);
        editor.putString("userPhone", phone);
        editor.putString("userEmail", email);
        editor.putBoolean("isLoggedIn", true);
        editor.apply();

        Toast.makeText(MainActivity.this, "Registration Successful!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(MainActivity.this, UserTypeActivity.class);
        intent.putExtra("userName", name);
        startActivity(intent);
        finish();
    }
}
