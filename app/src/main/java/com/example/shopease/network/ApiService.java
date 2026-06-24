package com.example.shopease.network;

import com.example.shopease.models.Product;
import com.example.shopease.models.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    // Login

    @POST("login")
    Call<User> loginUser(
            @Body User user
    );

    // Register

    @POST("register")
    Call<User> registerUser(
            @Body User user
    );

    // Get Products

    @GET("products")
    Call<List<Product>> getProducts();
}