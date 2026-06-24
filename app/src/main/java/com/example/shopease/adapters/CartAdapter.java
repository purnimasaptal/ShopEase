package com.example.shopease.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopease.R;
import com.example.shopease.models.Cart;
import com.example.shopease.utils.CartManager;

import java.util.List;

public class CartAdapter
        extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private final List<Cart> cartList;

    public CartAdapter(List<Cart> cartList) {
        this.cartList = cartList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view =
                LayoutInflater.from(
                        parent.getContext()
                ).inflate(
                        R.layout.item_cart,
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

        Cart cart =
                cartList.get(position);

        holder.imgProduct.setImageResource(
                cart.getProduct().getImage()
        );

        holder.txtName.setText(
                cart.getProduct().getName()
        );

        holder.txtPrice.setText(
                "Price : ₹" +
                        cart.getProduct().getPrice()
        );

        holder.txtQty.setText(
                "Qty : " +
                        cart.getQuantity()
        );

        double total =
                cart.getProduct().getPrice()
                        * cart.getQuantity();

        holder.txtTotal.setText(
                "Total : ₹" + total
        );

        holder.btnRemove.setOnClickListener(v -> {

            CartManager.removeItem(
                    cart
            );

            notifyItemRemoved(
                    holder.getAdapterPosition()
            );

            notifyDataSetChanged();
        });
    }

    @Override
    public int getItemCount() {
        return cartList.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgProduct;

        TextView txtName;
        TextView txtPrice;
        TextView txtQty;
        TextView txtTotal;

        Button btnRemove;

        public ViewHolder(
                @NonNull View itemView
        ) {
            super(itemView);

            imgProduct =
                    itemView.findViewById(
                            R.id.imgCartProduct
                    );

            txtName =
                    itemView.findViewById(
                            R.id.txtName
                    );

            txtPrice =
                    itemView.findViewById(
                            R.id.txtPrice
                    );

            txtQty =
                    itemView.findViewById(
                            R.id.txtQty
                    );

            txtTotal =
                    itemView.findViewById(
                            R.id.txtTotal
                    );

            btnRemove =
                    itemView.findViewById(
                            R.id.btnRemove
                    );
        }
    }
}