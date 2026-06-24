package com.example.shopease.utils;

import com.example.shopease.models.Product;

import java.util.ArrayList;
import java.util.List;

public class WishlistManager {

    private static final List<Product> wishlist =
            new ArrayList<>();

    public static void addToWishlist(Product product) {

        for(Product p : wishlist){

            if(p.getId() == product.getId()){
                return;
            }
        }

        wishlist.add(product);
    }

    public static List<Product> getWishlist() {
        return wishlist;
    }

    public static void remove(Product product){
        wishlist.remove(product);
    }
}