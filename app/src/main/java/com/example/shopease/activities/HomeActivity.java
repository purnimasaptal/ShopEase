package com.example.shopease.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopease.R;
import com.example.shopease.adapters.ProductAdapter;
import com.example.shopease.models.Product;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView recyclerProducts;
    private ProductAdapter adapter;
    private EditText etSearch;

    private List<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        etSearch = findViewById(R.id.etSearch);
        recyclerProducts = findViewById(R.id.recyclerProducts);

        recyclerProducts.setLayoutManager(
                new GridLayoutManager(this, 2)
        );

        loadProducts();

        setupSearch();

        setupCartButton();

        setupBottomNavigation();
    }

    private void loadProducts() {

        productList = new ArrayList<>();

        productList.add(
                new Product(
                        1,
                        "iPhone 15",
                        79999,
                        R.drawable.iphone,
                        4.8f
                )
        );

        productList.add(
                new Product(
                        2,
                        "Samsung Galaxy S24",
                        69999,
                        R.drawable.samsung,
                        4.7f
                )
        );

        productList.add(
                new Product(
                        3,
                        "HP Laptop",
                        55000,
                        R.drawable.laptop,
                        4.5f
                )
        );

        productList.add(
                new Product(
                        4,
                        "Smart Watch",
                        4999,
                        R.drawable.watch,
                        4.3f
                )
        );

        productList.add(
                new Product(
                        5,
                        "Headphones",
                        2999,
                        R.drawable.headphones,
                        4.6f
                )
        );

        adapter = new ProductAdapter(
                productList,
                product -> {

                    Intent intent =
                            new Intent(
                                    HomeActivity.this,
                                    ProductDetailsActivity.class
                            );

                    intent.putExtra(
                            "productName",
                            product.getName()
                    );

                    intent.putExtra(
                            "productPrice",
                            product.getPrice()
                    );

                    intent.putExtra(
                            "productImage",
                            product.getImage()
                    );

                    intent.putExtra(
                            "productRating",
                            product.getRating()
                    );

                    startActivity(intent);
                }
        );

        recyclerProducts.setAdapter(adapter);
    }

    private void setupSearch() {

        etSearch.addTextChangedListener(
                new TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s,
                            int start,
                            int count,
                            int after
                    ) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s,
                            int start,
                            int before,
                            int count
                    ) {

                        adapter.filter(
                                s.toString()
                        );
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s
                    ) {
                    }
                }
        );
    }

    private void setupCartButton() {

        FloatingActionButton fabCart =
                findViewById(R.id.fabCart);

        fabCart.setOnClickListener(v ->

                startActivity(
                        new Intent(
                                HomeActivity.this,
                                CartActivity.class
                        )
                )
        );
    }

    private void setupBottomNavigation() {

        BottomNavigationView bottomNavigation =
                findViewById(
                        R.id.bottomNavigation
                );

        bottomNavigation.setSelectedItemId(
                R.id.nav_home
        );

        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                return true;
            }

            if (id == R.id.nav_cart) {

                startActivity(
                        new Intent(
                                this,
                                CartActivity.class
                        )
                );

                return true;
            }

            if (id == R.id.nav_orders) {

                startActivity(
                        new Intent(
                                this,
                                OrdersActivity.class
                        )
                );

                return true;
            }

            if (id == R.id.nav_profile) {

                startActivity(
                        new Intent(
                                this,
                                ProfileActivity.class
                        )
                );

                return true;
            }

            return false;
        });
    }
}