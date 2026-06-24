package com.example.shopease.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.shopease.R;
import com.example.shopease.utils.CartManager;
import com.example.shopease.utils.OrderManager;
import com.example.shopease.utils.SessionManager;

public class ProfileActivity extends AppCompatActivity {

    private TextView txtName;
    private TextView txtEmail;
    private TextView txtOrdersCount;
    private TextView txtCartCount;

    private Button btnOrders;
    private Button btnCart;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        txtName = findViewById(R.id.txtName);
        txtEmail = findViewById(R.id.txtEmail);
        txtOrdersCount = findViewById(R.id.txtOrdersCount);
        txtCartCount = findViewById(R.id.txtCartCount);

        btnOrders = findViewById(R.id.btnOrders);
        btnCart = findViewById(R.id.btnCart);
        btnLogout = findViewById(R.id.btnLogout);

        txtName.setText("ShopEase User");

        txtName.setText(
                SessionManager.getUserName(this)
        );

        txtOrdersCount.setText(
                String.valueOf(
                        OrderManager.getOrders().size()
                )
        );

        txtCartCount.setText(
                String.valueOf(
                        CartManager.getCartItems().size()
                )
        );

        btnOrders.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                this,
                                OrdersActivity.class
                        )
                )
        );

        btnCart.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                this,
                                CartActivity.class
                        )
                )
        );

        btnLogout.setOnClickListener(v -> {

            SessionManager.logout(this);

            startActivity(
                    new Intent(
                            this,
                            LoginActivity.class
                    )
            );

            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        txtOrdersCount.setText(
                String.valueOf(
                        OrderManager.getOrders().size()
                )
        );

        txtCartCount.setText(
                String.valueOf(
                        CartManager.getCartItems().size()
                )
        );
    }
}