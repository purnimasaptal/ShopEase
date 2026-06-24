package com.example.shopease.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopease.R;
import com.example.shopease.adapters.CartAdapter;
import com.example.shopease.models.Cart;
import com.example.shopease.utils.CartManager;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerCart;
    private Button btnCheckout;

    private TextView txtGrandTotal;
    private TextView txtItems;
    private TextView txtEmptyCart;

    private CartAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerCart =
                findViewById(R.id.recyclerCart);

        btnCheckout =
                findViewById(R.id.btnCheckout);

        txtGrandTotal =
                findViewById(R.id.txtGrandTotal);

        txtItems =
                findViewById(R.id.txtItems);

        txtEmptyCart =
                findViewById(R.id.txtEmptyCart);

        recyclerCart.setLayoutManager(
                new LinearLayoutManager(this)
        );

        loadCart();

        btnCheckout.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            CartActivity.this,
                            CheckoutActivity.class
                    )
            );

        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCart();
    }

    private void loadCart() {

        List<Cart> cartList =
                CartManager.getCartItems();

        adapter =
                new CartAdapter(cartList);

        recyclerCart.setAdapter(adapter);

        if(cartList.isEmpty()){

            txtEmptyCart.setText(
                    "Your Cart Is Empty 🛒"
            );

            txtGrandTotal.setText(
                    "₹0"
            );

            txtItems.setText(
                    "Items: 0"
            );

            return;
        }

        double grandTotal = 0;

        int totalItems = 0;

        for (Cart cart : cartList) {

            grandTotal +=
                    cart.getProduct().getPrice()
                            * cart.getQuantity();

            totalItems +=
                    cart.getQuantity();
        }

        txtItems.setText(
                "Items: " + totalItems
        );

        txtGrandTotal.setText(
                "Grand Total: ₹" + grandTotal
        );

        txtEmptyCart.setText("");
    }
}