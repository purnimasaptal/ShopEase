package com.example.shopease.models;

public class Product {

    private int id;
    private String name;
    private double price;
    private int image;
    private float rating;

    public Product(
            int id,
            String name,
            double price,
            int image,
            float rating
    ) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.image = image;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getImage() {
        return image;
    }

    public float getRating() {
        return rating;
    }
}