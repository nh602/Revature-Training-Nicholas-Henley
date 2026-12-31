package com.cts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.cts.entity.Product;
import com.cts.repository.ProductRepository;

@Service
public class ProductService implements IProductService {
    final ProductRepository productRepository;
    final Environment environment;

    public ProductService(ProductRepository productRepository, Environment environment) {
        super();
        this.productRepository = productRepository;
        this.environment = environment;
    }
    
    @Override
    public List<Product> getAllProducts() {
        System.out.println("Application name is: " + environment.getProperty("spring.application.name"));
        return productRepository.loadProducts();
    }

    public Optional<Product> getProductById(int id) {
        return this.productRepository.getProductById(id);
    }

    public Product createProduct(Product p) {
        return this.productRepository.saveProduct(p);
    }

    public Optional<Product> updateProduct(Product p) {
        return this.productRepository.updateProduct(p);
    }

    public void deleteProduct(int id) {
        this.productRepository.deleteProduct(id);
    }
}
