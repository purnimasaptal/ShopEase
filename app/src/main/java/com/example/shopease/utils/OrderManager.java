package com.example.shopease.utils;

import com.example.shopease.models.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    private static final List<Order> orderList =
            new ArrayList<>();

    public static void addOrder(Order order) {
        orderList.add(order);
    }

    public static List<Order> getOrders() {
        return orderList;
    }

    public static void clearOrders() {
        orderList.clear();
    }
}