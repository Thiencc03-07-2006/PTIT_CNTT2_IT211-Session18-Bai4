package com.btvn.bai4.service.impl;

import com.btvn.bai4.entity.Product;
import com.btvn.bai4.repository.ProductRepository;
import com.btvn.bai4.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.getProductById(id);
    }

    @Override
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Product product, Long id) {
        Product oldProduct = getProductById(id);
        oldProduct.setName(product.getName());
        oldProduct.setDescription(product.getDescription());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setSize(product.getSize());
        oldProduct.setToppings(product.getToppings());

        return productRepository.save(oldProduct);
    }

    @Override
    public void deleteProductById(Long id) {
        Product oldProduct = getProductById(id);
        productRepository.delete(oldProduct);
    }
}
