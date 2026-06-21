package com.wabi.amazon.swing.service;

import com.wabi.amazon.swing.model.CartItem;
import com.wabi.amazon.swing.model.Product;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CartService {
    private final Map<String, CartItem> items = new LinkedHashMap<>();

    public void add(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        CartItem existing = items.get(product.getId());
        if (existing == null) {
            items.put(product.getId(), new CartItem(product, quantity));
        } else {
            existing.addQuantity(quantity);
        }
    }

    public void setQuantity(String productId, int quantity) {
        CartItem item = items.get(productId);
        if (item == null) {
            return;
        }
        if (quantity <= 0) {
            items.remove(productId);
        } else {
            item.setQuantity(quantity);
        }
    }

    public void remove(String productId) {
        items.remove(productId);
    }

    public List<CartItem> items() {
        return new ArrayList<>(items.values());
    }

    public long total() {
        long sum = 0;
        for (CartItem item : items.values()) {
            sum += item.getLineTotal();
        }
        return sum;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}
