package com.example.shopease.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.shopease.R;
import com.example.shopease.models.Product;
import com.example.shopease.utils.CartManager;

public class ProductDetailsActivity extends AppCompatActivity {

    private ImageView imgProduct;
    private TextView txtName;
    private TextView txtPrice;
    private TextView txtDescription;

    private Button btnAddToCart;
    private Button btnBuyNow;

    private Product currentProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        imgProduct = findViewById(R.id.imgProduct);
        txtName = findViewById(R.id.txtProductName);
        txtPrice = findViewById(R.id.txtPrice);
        txtDescription = findViewById(R.id.txtDescription);

        btnAddToCart = findViewById(R.id.btnAddToCart);
        btnBuyNow = findViewById(R.id.btnBuyNow);

        String name =
                getIntent().getStringExtra("productName");

        double price =
                getIntent().getDoubleExtra(
                        "productPrice",
                        0
                );

        int image =
                getIntent().getIntExtra(
                        "productImage",
                        0
                );

        txtName.setText(name);

        txtPrice.setText(
                "₹" + price
        );

        imgProduct.setImageResource(image);

        txtDescription.setText(
                "Premium quality " + name +
                        ". Designed with modern technology and excellent performance. Perfect for daily use and long-lasting reliability."
        );

        currentProduct =
                new Product(
                        1,
                        name,
                        price,
                        image,
                        4.5f
                );

        btnAddToCart.setOnClickListener(v -> {

            CartManager.addToCart(
                    currentProduct
            );

            Toast.makeText(
                    this,
                    "Added To Cart",
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnBuyNow.setOnClickListener(v -> {

            CartManager.addToCart(
                    currentProduct
            );

            startActivity(
                    new Intent(
                            ProductDetailsActivity.this,
                            CartActivity.class
                    )
            );
        });
    }
}