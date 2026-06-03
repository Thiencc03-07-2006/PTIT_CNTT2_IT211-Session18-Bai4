package com.btvn.bai4.service;

import com.btvn.bai4.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product addProduct(Product product);
    Product updateProduct(Product product, Long id);
    void deleteProductById(Long id);
}
