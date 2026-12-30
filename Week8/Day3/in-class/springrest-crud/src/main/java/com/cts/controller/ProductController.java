package com.cts.controller;

import com.cts.service.IProductService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Product;
import com.cts.exception.ResourceNotFoundException;

@RestController
@RequestMapping("/api")
public class ProductController {
    private final IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/hello")
    public String printHello() {
        return "Hello, Spring!";
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id) throws ResourceNotFoundException{
        return productService.getProductById(id).orElseThrow(
                () -> new ResourceNotFoundException("The requested product ID " + id + " is not available"));
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product p) {
        return this.productService.createProduct(p);
    }

    @PutMapping("/products")
    public Product updateProduct(@RequestBody Product p) {
        return this.productService.updateProduct(p).get();
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable int id) {
        this.productService.deleteProduct(id);
    }
}