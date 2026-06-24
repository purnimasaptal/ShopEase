package com.example.shopease.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.shopease.R;
import com.example.shopease.models.Cart;
import com.example.shopease.models.Order;
import com.example.shopease.utils.CartManager;
import com.example.shopease.utils.OrderManager;

import java.util.List;

public class CheckoutActivity
        extends AppCompatActivity {

    Button btnPlaceOrder;

    @Override
    protected void onCreate(
            Bundle savedInstanceState
    ) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_checkout
        );

        btnPlaceOrder =
                findViewById(
                        R.id.btnPlaceOrder
                );

        btnPlaceOrder.setOnClickListener(v -> {

            List<Cart> cartItems =
                    CartManager.getCartItems();

            if (cartItems.isEmpty()) {

                Toast.makeText(
                        this,
                        "Cart is Empty",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            for (Cart cart : cartItems) {

                Order order =
                        new Order(
                                cart.getProduct().getImage(),
                                cart.getProduct().getName(),
                                cart.getProduct().getPrice(),
                                cart.getQuantity(),
                                "Processing ⏳"
                        );

                OrderManager.addOrder(
                        order
                );
            }

            CartManager.clearCart();

            Toast.makeText(
                    this,
                    "Order Placed Successfully",
                    Toast.LENGTH_LONG
            ).show();

            finish();
        });
    }
}