package com.cts.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

import org.springframework.stereotype.Repository;

import com.cts.entity.Product;

@Repository
public class ProductRepository {
    private static final List<Product> products = new ArrayList<>();
    private static int nextId = 104;


    static {
        products.add(new Product(101, "Chair", 1500.0));
        products.add(new Product(102, "Table", 4500.0));
        products.add(new Product(103, "Laptop", 55000.0));
    }

    public List<Product> loadProducts() {
        return new ArrayList<Product>(ProductRepository.products);
    }

    public Optional<Product> getProductById(int id) {
        return ProductRepository.products.stream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .map(p -> new Product(p.getId(), p.getPName(), p.getPrice()));
    }

    public Product saveProduct(Product p) {
        p.setId(nextId);
        nextId++;
        ProductRepository.products.add(p);
        return p;
    }

    public Optional<Product> updateProduct(Product p) {
        return IntStream.range(0, products.size())
            .filter(i -> products.get(i).getId() == p.getId())
            .boxed()
            .findFirst()
            .map(i -> {
                products.set(i, p);
                return p;
            });
    }

    public void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }
}
