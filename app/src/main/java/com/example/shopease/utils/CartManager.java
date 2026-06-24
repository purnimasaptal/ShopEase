package com.example.shopease.utils;

import com.example.shopease.models.Cart;
import com.example.shopease.models.Product;

import java.util.ArrayList;
import java.util.List;

public class CartManager {

    private static final List<Cart> cartItems =
            new ArrayList<>();

    public static void removeItem(
            Cart cart
    ) {
        cartItems.remove(cart);
    }
    public static void addToCart(Product product) {

        for (Cart item : cartItems) {

            if (item.getProduct().getId()
                    == product.getId()) {

                item.setQuantity(
                        item.getQuantity() + 1
                );

                return;
            }
        }

        cartItems.add(
                new Cart(product, 1)
        );
    }

    public static List<Cart> getCartItems() {
        return cartItems;
    }

    public static void clearCart() {
        cartItems.clear();
    }
}