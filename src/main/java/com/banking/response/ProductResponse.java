package com.banking.response;

import java.util.List;
import com.banking.model.Product;
import com.banking.model.CartItem;


public class ProductResponse {
    private List<Product> products;
    private List<CartItem> cartItems;
    private double cartTotal;
    private int cartCount;

    // Getters and setters for the fields

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    public double getCartTotal() {
        return cartTotal;
    }

    public void setCartTotal(double cartTotal) {
        this.cartTotal = cartTotal;
    }

    public int getCartCount() {
        return cartCount;
    }

    public void setCartCount(int cartCount) {
        this.cartCount = cartCount;
    }
}