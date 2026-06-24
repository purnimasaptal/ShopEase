package com.example.shopease.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopease.R;
import com.example.shopease.models.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductAdapter
        extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private List<Product> productList;
    private final List<Product> originalList;
    private final OnProductClickListener listener;

    public interface OnProductClickListener {
        void onProductClick(Product product);
    }

    public ProductAdapter(
            List<Product> productList,
            OnProductClickListener listener
    ) {
        this.productList = new ArrayList<>(productList);
        this.originalList = new ArrayList<>(productList);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view =
                LayoutInflater.from(
                        parent.getContext()
                ).inflate(
                        R.layout.item_product,
                        parent,
                        false
                );

        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ProductViewHolder holder,
            int position
    ) {

        Product product =
                productList.get(position);

        holder.txtProductName.setText(
                product.getName()
        );

        holder.txtPrice.setText(
                "₹" + product.getPrice()
        );

        holder.imgProduct.setImageResource(
                product.getImage()
        );

        holder.itemView.setOnClickListener(v -> {

            if (listener != null) {

                listener.onProductClick(
                        product
                );
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    // Search Filter

    public void filter(String query) {

        productList.clear();

        if (query == null || query.trim().isEmpty()) {

            productList.addAll(
                    originalList
            );

        } else {

            query =
                    query.toLowerCase()
                            .trim();

            for (Product product : originalList) {

                if (product.getName()
                        .toLowerCase()
                        .contains(query)) {

                    productList.add(product);
                }
            }
        }

        notifyDataSetChanged();
    }

    // Refresh Product List

    public void setProducts(
            List<Product> products
    ) {

        productList.clear();
        productList.addAll(products);

        notifyDataSetChanged();
    }

    public static class ProductViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgProduct;
        TextView txtProductName;
        TextView txtPrice;

        public ProductViewHolder(
                @NonNull View itemView
        ) {

            super(itemView);

            imgProduct =
                    itemView.findViewById(
                            R.id.imgProduct
                    );

            txtProductName =
                    itemView.findViewById(
                            R.id.txtProductName
                    );

            txtPrice =
                    itemView.findViewById(
                            R.id.txtPrice
                    );
        }
    }
}