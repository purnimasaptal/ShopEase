package com.example.shopease.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.shopease.R;
import com.example.shopease.database.DatabaseHelper;
import com.example.shopease.utils.SessionManager;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail;
    private EditText etPassword;

    private Button btnLogin;
    private TextView tvRegister;

    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        databaseHelper = new DatabaseHelper(this);

        btnLogin.setOnClickListener(v -> loginUser());

        tvRegister.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            RegisterActivity.class
                    )
            );

        });
    }

    private void loginUser() {

        String email =
                etEmail.getText().toString().trim();

        String password =
                etPassword.getText().toString().trim();

        if (email.isEmpty()) {

            etEmail.setError("Enter Email");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

            etEmail.setError("Invalid Email");
            return;
        }

        if (password.isEmpty()) {

            etPassword.setError("Enter Password");
            return;
        }

        boolean success =
                databaseHelper.loginUser(
                        email,
                        password
                );

        if (success) {

            sessionManager.createLoginSession(
                    this,
                    "ShopEase User",
                    email
            );

            Toast.makeText(
                    this,
                    "Login Successful",
                    Toast.LENGTH_SHORT
            ).show();

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            HomeActivity.class
                    )
            );

            finish();

        } else {

            Toast.makeText(
                    this,
                    "Invalid Email or Password",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}