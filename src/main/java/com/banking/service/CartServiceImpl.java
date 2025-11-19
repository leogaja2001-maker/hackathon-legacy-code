package com.banking.service;

import com.banking.dao.ProductDAO;
import com.banking.model.CartItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    private final ProductDAO productDAO;
    private final com.banking.dao.CartItemDAO cartItemDAO;

    @Autowired
    public CartServiceImpl(ProductDAO productDAO, com.banking.dao.CartItemDAO cartItemDAO) {
        this.productDAO = productDAO;
        this.cartItemDAO = cartItemDAO;
    }

    @Override
    public List<CartItem> getCartItems(int userId) {
        return cartItemDAO.findByUserId(userId);
    }

    @Override
    public CartItem getCartItemById(int cartItemId) {
        return cartItemDAO.findById(cartItemId).orElse(null);
    }

    @Override
    public List<CartItem> getCartItemsByUserId(int userId) {
        return cartItemDAO.findByUserId(userId);
    }

    @Override
    public boolean addCartItem(CartItem cartItem) {
        cartItemDAO.save(cartItem);
        return true;
    }

    @Override
    public boolean updateCartItem(CartItem cartItem) {
        cartItemDAO.save(cartItem);
        return true;
    }

    @Override
    public boolean deleteCartItem(int cartItemId) {
        cartItemDAO.deleteById(cartItemId);
        return true;
    }
}
