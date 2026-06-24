package com.example.shopease.models;

public class Order {

    private int image;
    private String productName;
    private double price;
    private int quantity;
    private String status;

    public Order(
            int image,
            String productName,
            double price,
            int quantity,
            String status
    ) {
        this.image = image;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.status = status;
    }

    public int getImage() {
        return image;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }
}