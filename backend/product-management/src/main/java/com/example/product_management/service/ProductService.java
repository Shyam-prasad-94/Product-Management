package com.example.product_management.service;


import java.util.List;

import com.example.product_management.entity.Product;

public interface ProductService {

    Product addProduct(Product product);

    List<Product> getAllProducts();

    Product updateProduct(Long id, Product product);

    void deactivateProduct(Long id);
    
    void activateProduct(Long id);

}

