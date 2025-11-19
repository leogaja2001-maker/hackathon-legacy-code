<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ecommerce.model.Product" %>
<%@ page import="com.ecommerce.model.CartItem" %>
<%@ page import="com.ecommerce.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - E-Commerce Portal</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
        }
        .header {
            background-color: #2196F3;
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .container {
            max-width: 1200px;
            margin: 20px auto;
            padding: 0 20px;
        }
        .welcome {
            background: white;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 20px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .section {
            background: white;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 20px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        h2 {
            color: #333;
            margin-bottom: 15px;
        }
        .products-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
            gap: 20px;
        }
        .product-card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 15px;
            background: #fafafa;
        }
        .product-card h3 {
            color: #2196F3;
            margin-bottom: 10px;
        }
        .product-card p {
            color: #666;
            margin-bottom: 10px;
        }
        .price {
            font-size: 20px;
            font-weight: bold;
            color: #4CAF50;
            margin-bottom: 10px;
        }
        .add-to-cart {
            display: flex;
            gap: 10px;
            align-items: center;
        }
        .add-to-cart input {
            width: 60px;
            padding: 5px;
            border: 1px solid #ddd;
            border-radius: 4px;
        }
        .add-to-cart button {
            padding: 8px 15px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .add-to-cart button:hover {
            background-color: #45a049;
        }
        .cart-table {
            width: 100%;
            border-collapse: collapse;
        }
        .cart-table th, .cart-table td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        .cart-table th {
            background-color: #f8f8f8;
            font-weight: bold;
        }
        .remove-btn {
            padding: 5px 10px;
            background-color: #f44336;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .remove-btn:hover {
            background-color: #da190b;
        }
        .cart-total {
            text-align: right;
            font-size: 20px;
            font-weight: bold;
            margin-top: 15px;
            color: #4CAF50;
        }
        .logout-btn {
            background-color: #f44336;
            color: white;
            padding: 8px 15px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
        }
        .empty-cart {
            text-align: center;
            color: #999;
            padding: 20px;
        }
    </style>
</head>
<body>
    <%
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login");
            return;
        }
        
        List<Product> products = (List<Product>) request.getAttribute("products");
        List<CartItem> cartItems = (List<CartItem>) request.getAttribute("cartItems");
        Double cartTotal = (Double) request.getAttribute("cartTotal");
        Integer cartCount = (Integer) request.getAttribute("cartCount");
    %>
    
    <div class="header">
        <div>
            <h1>E-Commerce Portal</h1>
        </div>
        <div>
            <span>Welcome, <%= user.getFullName() != null ? user.getFullName() : user.getUsername() %>!</span>
            <a href="login" class="logout-btn">Logout</a>
        </div>
    </div>
    
    <div class="container">
        <div class="welcome">
            <h2>Dashboard Overview</h2>
            <p>Browse our products and manage your shopping cart</p>
            <p><strong>Cart Items:</strong> <%= cartCount %> | <strong>Cart Total:</strong> $<%= String.format("%.2f", cartTotal) %></p>
        </div>
        
        <!-- Products Section -->
        <div class="section">
            <h2>Available Products</h2>
            <div class="products-grid">
                <% for (Product product : products) { %>
                    <div class="product-card">
                        <h3><%= product.getName() %></h3>
                        <p><%= product.getDescription() %></p>
                        <div class="price">$<%= product.getPrice() %></div>
                        <p><strong>In Stock:</strong> <%= product.getStock() %></p>
                        
                        <form action="cart" method="post" class="add-to-cart">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden" name="productId" value="<%= product.getId() %>">
                            <input type="number" name="quantity" value="1" min="1" max="<%= product.getStock() %>">
                            <button type="submit">Add to Cart</button>
                        </form>
                    </div>
                <% } %>
            </div>
        </div>
        
        <!-- Shopping Cart Section -->
        <div class="section">
            <h2>Shopping Cart</h2>
            
            <% if (cartItems.isEmpty()) { %>
                <div class="empty-cart">Your cart is empty</div>
            <% } else { %>
                <table class="cart-table">
                    <thead>
                        <tr>
                            <th>Product</th>
                            <th>Price</th>
                            <th>Quantity</th>
                            <th>Subtotal</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (CartItem item : cartItems) { %>
                            <tr>
                                <td><%= item.getProductName() %></td>
                                <td>$<%= String.format("%.2f", item.getPrice()) %></td>
                                <td><%= item.getQuantity() %></td>
                                <td>$<%= String.format("%.2f", item.getSubtotal()) %></td>
                                <td>
                                    <form action="cart" method="post" style="display: inline;">
                                        <input type="hidden" name="action" value="remove">
                                        <input type="hidden" name="cartItemId" value="<%= item.getId() %>">
                                        <button type="submit" class="remove-btn">Remove</button>
                                    </form>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
                
                <div class="cart-total">
                    Total: $<%= String.format("%.2f", cartTotal) %>
                </div>
            <% } %>
        </div>
    </div>
</body>
</html>
