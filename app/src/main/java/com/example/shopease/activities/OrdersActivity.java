package com.example.shopease.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopease.R;
import com.example.shopease.adapters.OrderAdapter;
import com.example.shopease.models.Order;
import com.example.shopease.utils.OrderManager;

import java.util.List;

public class OrdersActivity extends AppCompatActivity {

    private RecyclerView recyclerOrders;
    private TextView txtEmptyOrders;

    private OrderAdapter adapter;
    private List<Order> orderList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        recyclerOrders =
                findViewById(
                        R.id.recyclerOrders
                );

        txtEmptyOrders =
                findViewById(
                        R.id.txtEmptyOrders
                );

        recyclerOrders.setLayoutManager(
                new LinearLayoutManager(this)
        );

        orderList =
                OrderManager.getOrders();

        if (orderList.isEmpty()) {

            txtEmptyOrders.setVisibility(
                    TextView.VISIBLE
            );

            recyclerOrders.setVisibility(
                    RecyclerView.GONE
            );

        } else {

            txtEmptyOrders.setVisibility(
                    TextView.GONE
            );

            recyclerOrders.setVisibility(
                    RecyclerView.VISIBLE
            );

            adapter =
                    new OrderAdapter(
                            orderList
                    );

            recyclerOrders.setAdapter(
                    adapter
            );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}