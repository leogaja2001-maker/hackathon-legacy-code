package com.banking.controller;

import com.banking.dao.ProductDAO;
import com.banking.model.CartItem;
import com.banking.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private com.banking.service.CartService cartService;

    @Autowired
    public CartController(com.banking.service.CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public ResponseEntity<Void> addToCart(@RequestBody CartItem cartItem, @RequestHeader("Authorization") String token) {
        User user = authenticateUser(token);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        cartItem.setUserId(user.getId());
        cartService.addCartItem(cartItem);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/remove")
    public ResponseEntity<Void> removeFromCart(@RequestParam int cartItemId, @RequestHeader("Authorization") String token) {
        User user = authenticateUser(token);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        cartService.deleteCartItem(cartItemId);
        return ResponseEntity.ok().build();
    }

    private User authenticateUser(String token) {
        // Implement token-based authentication logic here
        return null; // Placeholder
    }
}