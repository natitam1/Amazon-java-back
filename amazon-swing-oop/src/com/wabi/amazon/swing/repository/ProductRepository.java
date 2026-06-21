package com.wabi.amazon.swing.repository;

import com.wabi.amazon.swing.model.Product;

public class ProductRepository extends InMemoryRepository<Product> {
    @Override
    protected String prefix() {
        return "prd";
    }
}
