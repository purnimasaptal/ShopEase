package com.example.shopease.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.shopease.R;
import com.example.shopease.database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etEmail;
    private EditText etPassword;
    private Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName =
                findViewById(R.id.etName);

        etEmail =
                findViewById(R.id.etEmail);

        etPassword =
                findViewById(R.id.etPassword);

        btnRegister =
                findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {

            String name =
                    etName.getText()
                            .toString()
                            .trim();

            String email =
                    etEmail.getText()
                            .toString()
                            .trim();

            String password =
                    etPassword.getText()
                            .toString()
                            .trim();

            if (name.isEmpty()
                    || email.isEmpty()
                    || password.isEmpty()) {

                Toast.makeText(
                        this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            DatabaseHelper db =
                    new DatabaseHelper(this);

            boolean success =
                    db.registerUser(
                            name,
                            email,
                            password
                    );
            Toast.makeText(
                    this,
                    "Saved: " + success,
                    Toast.LENGTH_LONG
            ).show();
            if (success) {

                Toast.makeText(
                        this,
                        "Registration Successful",
                        Toast.LENGTH_SHORT
                ).show();

                startActivity(
                        new Intent(
                                RegisterActivity.this,
                                LoginActivity.class
                        )
                );

                finish();

            } else {

                Toast.makeText(
                        this,
                        "Registration Failed",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}