package com.wabi.amazon.swing.service;

import com.wabi.amazon.swing.model.CartItem;
import com.wabi.amazon.swing.model.Order;
import com.wabi.amazon.swing.model.OrderItem;
import com.wabi.amazon.swing.repository.OrderRepository;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private final OrderRepository orders;

    public OrderService(OrderRepository orders) {
        this.orders = orders;
    }

    public Order checkout(String userId, List<CartItem> cartItems) {
        if (cartItems == null || cartItems.isEmpty()) {
            throw new IllegalArgumentException("cart is empty");
        }
        List<OrderItem> orderItems = new ArrayList<>();
        long total = 0;
        for (CartItem item : cartItems) {
            OrderItem orderItem = new OrderItem(
                    item.getProduct().getId(),
                    item.getProduct().getTitle(),
                    item.getProduct().getPrice(),
                    item.getQuantity());
            orderItems.add(orderItem);
            total += orderItem.getLineTotal();
        }
        Order order = new Order(null, userId, orderItems, total, "PAID", Instant.now());
        return orders.save(order);
    }

    public List<Order> ordersForUser(String userId) {
        return orders.findByUserId(userId);
    }
}
