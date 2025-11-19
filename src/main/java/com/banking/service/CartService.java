package com.banking.service;

import com.banking.model.CartItem;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CartService {

    List<CartItem> getCartItems(int userId);

    CartItem getCartItemById(int cartItemId);

    // get cart items by user ID
    List<CartItem> getCartItemsByUserId(int userId);

    boolean addCartItem(CartItem cartItem);

    boolean updateCartItem(CartItem cartItem);

    boolean deleteCartItem(int cartItemId);
}