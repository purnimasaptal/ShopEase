package com.example.shopease.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.example.shopease.R;
import com.example.shopease.utils.SessionManager;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(() -> {

            Intent intent;

            if (SessionManager.isLoggedIn(
                    SplashActivity.this
            )) {

                intent = new Intent(
                        SplashActivity.this,
                        HomeActivity.class
                );

            } else {

                intent = new Intent(
                        SplashActivity.this,
                        LoginActivity.class
                );
            }

            startActivity(intent);
            finish();

        }, 2000);
    }
}