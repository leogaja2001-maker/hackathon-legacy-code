package com.banking.dao;

import com.banking.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemDAO extends JpaRepository<CartItem, Integer> {
    List<CartItem> findByUserId(int userId);
}
