package com.example.ecommerce.model;

import java.io.Serializable;

public class CartItem implements Serializable {
    private String productName;
    private Double price;
    private Integer quantity;

    public CartItem(String productName, Double price, Integer quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductName() { return productName; }
    public Double getPrice() { return price; }
    public Integer getQuantity() { return quantity; }
}
