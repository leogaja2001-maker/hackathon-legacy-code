package com.banking.controller;

import com.banking.model.CartItem;
import com.banking.model.Product;
import com.banking.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.banking.response.DashboardResponse;

import jakarta.servlet.http.HttpSession;
import com.banking.service.ProductService;
import com.banking.service.CartService;

import java.util.List;

@RestController
public class DashboardController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CartService cartService;

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardResponse> dashboard(HttpSession session) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        List<Product> products = productService.getAllProducts();
        List<CartItem> cartItems = cartService.getCartItemsByUserId(user.getId());

        double cartTotal = cartItems.stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();

       // DashboardResponse response = new DashboardResponse(products, cartItems, cartTotal, cartItems.size());

        DashboardResponse response = new DashboardResponse();
        response.setProducts(products);
        response.setCartItems(cartItems);
        response.setCartTotal(cartTotal);
        response.setCartCount(cartItems.size());    
        return ResponseEntity.ok(response);
    }
}

