package com.wabi.amazon.swing.service;

import com.wabi.amazon.swing.model.Product;
import com.wabi.amazon.swing.repository.ProductRepository;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

public class ProductService {
    private final ProductRepository products;

    public ProductService(ProductRepository products) {
        this.products = products;
    }

    public List<Product> list() {
        return products.findAll();
    }

    public Optional<Product> get(String id) {
        return products.findById(id);
    }

    public Product create(String title, String description, long price) {
        validate(title, price);
        Product product = new Product(null, title.trim(), safe(description), price, Instant.now());
        return products.save(product);
    }

    public Product update(String id, String title, String description, long price) {
        validate(title, price);
        Product product = products.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("product not found"));
        product.setTitle(title.trim());
        product.setDescription(safe(description));
        product.setPrice(price);
        return products.save(product);
    }

    public boolean delete(String id) {
        return products.deleteById(id);
    }

    private void validate(String title, long price) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("title is required");
        }
        if (price < 0) {
            throw new IllegalArgumentException("price must be >= 0");
        }
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}
