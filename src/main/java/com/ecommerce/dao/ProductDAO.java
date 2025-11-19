package com.ecommerce.dao;

import com.ecommerce.model.Product;
import com.ecommerce.model.CartItem;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class ProductDAO {
    private JdbcTemplate jdbcTemplate;

    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    // Get all products
    public List<Product> getAllProducts() {
        String sql = "SELECT * FROM products WHERE stock > 0 ORDER BY name";
        return jdbcTemplate.query(sql, new ProductRowMapper());
    }

    // Get product by ID
    public Product getProductById(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new ProductRowMapper(), id);
        } catch (Exception e) {
            return null;
        }
    }

    // Add to cart
    public boolean addToCart(int userId, int productId, int quantity) {
        String checkSql = "SELECT COUNT(*) FROM cart_items WHERE user_id = ? AND product_id = ?";
        Integer count = jdbcTemplate.queryForObject(checkSql, Integer.class, userId, productId);
        
        if (count != null && count > 0) {
            // Update quantity
            String updateSql = "UPDATE cart_items SET quantity = quantity + ? WHERE user_id = ? AND product_id = ?";
            return jdbcTemplate.update(updateSql, quantity, userId, productId) > 0;
        } else {
            // Insert new
            String insertSql = "INSERT INTO cart_items (user_id, product_id, quantity) VALUES (?, ?, ?)";
            return jdbcTemplate.update(insertSql, userId, productId, quantity) > 0;
        }
    }

    // Get cart items for user
    public List<CartItem> getCartItems(int userId) {
        String sql = "SELECT c.id, c.user_id, c.product_id, c.quantity, p.name, p.price " +
                     "FROM cart_items c JOIN products p ON c.product_id = p.id " +
                     "WHERE c.user_id = ?";
        return jdbcTemplate.query(sql, new CartItemRowMapper(), userId);
    }

    // Remove from cart
    public boolean removeFromCart(int cartItemId, int userId) {
        String sql = "DELETE FROM cart_items WHERE id = ? AND user_id = ?";
        return jdbcTemplate.update(sql, cartItemId, userId) > 0;
    }

    // Clear cart
    public boolean clearCart(int userId) {
        String sql = "DELETE FROM cart_items WHERE user_id = ?";
        return jdbcTemplate.update(sql, userId) > 0;
    }

    // RowMapper for Product
    private static class ProductRowMapper implements RowMapper<Product> {
        @Override
        public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
            Product product = new Product();
            product.setId(rs.getInt("id"));
            product.setName(rs.getString("name"));
            product.setDescription(rs.getString("description"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setStock(rs.getInt("stock"));
            product.setCreatedAt(rs.getTimestamp("created_at"));
            return product;
        }
    }

    // RowMapper for CartItem
    private static class CartItemRowMapper implements RowMapper<CartItem> {
        @Override
        public CartItem mapRow(ResultSet rs, int rowNum) throws SQLException {
            CartItem item = new CartItem();
            item.setId(rs.getInt("id"));
            item.setUserId(rs.getInt("user_id"));
            item.setProductId(rs.getInt("product_id"));
            item.setQuantity(rs.getInt("quantity"));
            item.setProductName(rs.getString("name"));
            // price column is DECIMAL; map to double
            item.setPrice(rs.getBigDecimal("price").doubleValue());
            return item;
        }
    }
}
