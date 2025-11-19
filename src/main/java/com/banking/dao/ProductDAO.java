package com.banking.dao;

import com.banking.model.Product;
import com.banking.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface ProductDAO extends JpaRepository<Product, Integer> {

    // Get all products
    List<Product> findAll();

    // Get product by ID
    Product findById(int productId);

    // generate Add to cart by passing the user ID, product ID, and quantity with @Query
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO cart_items (user_id, product_id, quantity) VALUES (:userId, :productId, :quantity)", nativeQuery = true)
    void addToCart(@Param("userId") int userId, @Param("productId") int productId, @Param("quantity") int quantity);

    // Remove from cart by passing the cart item ID and user ID with @Query
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM cart_items WHERE id = :cartItemId AND user_id = :userId", nativeQuery = true)
    void removeFromCart(@Param("cartItemId") int cartItemId, @Param("userId") int userId);

    // Clear cart by user ID
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM cart_items WHERE user_id = :userId", nativeQuery = true)
    void clearCart(@Param("userId") int userId);

    // Update product
    // Note: JpaRepository already provides `save` and update capability.

    // Search for products by name
    List<Product> findByNameContaining(String name);

    // Get product by ID
    Product getProductById(int productId);

    // Get cart items by user ID
    @Query(value = "SELECT * FROM cart_items WHERE user_id = :userId", nativeQuery = true)
    List<CartItem> getCartItems(@Param("userId") int userId);
}