package com.wabi.amazon.swing.repository;

import com.wabi.amazon.swing.model.Order;
import java.util.List;
import java.util.stream.Collectors;

public class OrderRepository extends InMemoryRepository<Order> {
    @Override
    protected String prefix() {
        return "ord";
    }

    public List<Order> findByUserId(String userId) {
        return snapshot().stream()
                .filter(order -> order.getUserId() != null && order.getUserId().equals(userId))
                .collect(Collectors.toList());
    }
}
