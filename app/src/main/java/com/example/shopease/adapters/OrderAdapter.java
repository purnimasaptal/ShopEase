package com.example.shopease.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopease.R;
import com.example.shopease.models.Order;

import java.util.List;

public class OrderAdapter
        extends RecyclerView.Adapter<OrderAdapter.ViewHolder> {

    private final List<Order> orderList;

    public OrderAdapter(List<Order> orderList) {
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_order,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position
    ) {

        Order order = orderList.get(position);

        holder.imgOrder.setImageResource(
                order.getImage()
        );

        holder.txtName.setText(
                order.getProductName()
        );

        holder.txtPrice.setText(
                "₹" + order.getPrice()
        );

        holder.txtQty.setText(
                "Qty : " + order.getQuantity()
        );

        holder.txtStatus.setText(
                order.getStatus()
        );
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgOrder;
        TextView txtName;
        TextView txtPrice;
        TextView txtQty;
        TextView txtStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgOrder =
                    itemView.findViewById(
                            R.id.imgOrder
                    );

            txtName =
                    itemView.findViewById(
                            R.id.txtOrderName
                    );

            txtPrice =
                    itemView.findViewById(
                            R.id.txtOrderPrice
                    );

            txtQty =
                    itemView.findViewById(
                            R.id.txtOrderQty
                    );

            txtStatus =
                    itemView.findViewById(
                            R.id.txtOrderStatus
                    );
        }
    }
}