package com.example.keyce.product.service;

import com.example.keyce.product.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product create(Product product);
    List<Product> getAllProduct();
    Optional<Product> getProductById(Long id);
    Product update(Long id, Product product);
    void delete(Long id);
}
