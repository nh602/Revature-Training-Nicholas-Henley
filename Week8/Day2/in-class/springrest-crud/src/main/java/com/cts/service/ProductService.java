package com.cts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cts.entity.Product;
import com.cts.repository.ProductRepository;

@Service
public class ProductService implements IProductService {
    final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        super();
        this.productRepository = productRepository;
    }
    
    @Override
    public List<Product> getAllProducts() {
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
