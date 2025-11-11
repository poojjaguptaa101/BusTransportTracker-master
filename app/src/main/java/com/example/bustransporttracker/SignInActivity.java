package com.example.bustransporttracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class SignInActivity extends AppCompatActivity {

    private TextInputEditText etSignInEmail, etSignInPhone;
    private Button btnSignIn;
    private TextView tvBackToRegister;
    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "BusTrackerPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etSignInEmail = findViewById(R.id.etSignInEmail);
        etSignInPhone = findViewById(R.id.etSignInPhone);
        btnSignIn = findViewById(R.id.btnSignIn);
        tvBackToRegister = findViewById(R.id.tvBackToRegister);
    }

    private void setupListeners() {
        btnSignIn.setOnClickListener(v -> {
            if (validateAndSignIn()) {
                signInUser();
            }
        });

        tvBackToRegister.setOnClickListener(v -> finish());
    }

    private boolean validateAndSignIn() {
        String email = etSignInEmail.getText().toString().trim();
        String phone = etSignInPhone.getText().toString().trim();

        if (email.isEmpty() && phone.isEmpty()) {
            Toast.makeText(this, "Please enter either email or phone number", Toast.LENGTH_SHORT).show();
            return false;
        }

        String savedEmail = sharedPreferences.getString("userEmail", "");
        String savedPhone = sharedPreferences.getString("userPhone", "");

        boolean emailMatches = !email.isEmpty() && email.equals(savedEmail);
        boolean phoneMatches = !phone.isEmpty() && phone.equals(savedPhone);

        if (!emailMatches && !phoneMatches) {
            Toast.makeText(this, "User not found. Please register first.", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void signInUser() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("isLoggedIn", true);
        editor.apply();

        String userName = sharedPreferences.getString("userName", "");
        Toast.makeText(this, "Welcome back, " + userName + "!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(SignInActivity.this, UserTypeActivity.class);
        intent.putExtra("userName", userName);
        startActivity(intent);
        finish();
    }
}
