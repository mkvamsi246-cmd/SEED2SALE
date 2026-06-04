package com.seed2sale.backend.dto;

import java.util.List;

import com.seed2sale.backend.entity.OrderItem;

public class OrderRequestDTO {
    private String name;
    private String phone;
    private String address;
    private String customerUsername; // The username of the logged-in customer
    private List<OrderItem> cart;

    // Getters and Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public void setCustomerUsername(String customerUsername) {
        this.customerUsername = customerUsername;
    }

    public List<OrderItem> getCart() {
        return cart;
    }

    public void setCart(List<OrderItem> cart) {
        this.cart = cart;
    }
}