package com.banking.controller;

import com.banking.dao.ProductDAO;
import com.banking.model.CartItem;
import com.banking.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.banking.response.ProductResponse;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    private ProductDAO productDAO;

    @GetMapping("/products")
    public ResponseEntity<ProductResponse> showProducts() {
        List<Product> products = productDAO.findAll();
        List<CartItem> cartItems = productDAO.getCartItems(1); // Replace 1 with the actual user ID

        double cartTotal = cartItems.stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
        int cartCount = cartItems.size();

        ProductResponse response = new ProductResponse();
        response.setProducts(products);
        response.setCartItems(cartItems);
        response.setCartTotal(cartTotal);
        response.setCartCount(cartCount);

        return ResponseEntity.ok(response);
    }
}