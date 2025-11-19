package com.banking.service;

import com.banking.dao.ProductDAO;
import com.banking.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductDAO productDAO;

    @Autowired
    public ProductServiceImpl(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    @Override
    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }

    @Override
    public Product getProductById(int productId) {
        return productDAO.getProductById(productId);
    }

    @Override
    public boolean addProduct(Product product) {
        productDAO.save(product);
        return true;
    }

    @Override
    public boolean updateProduct(Product product) {
        productDAO.save(product);
        return true;
    }

    @Override
    public boolean deleteProduct(int productId) {
        productDAO.deleteById(productId);
        return true;
    }
}
