package com.wabi.amazon.swing.model;

public class OrderItem {
    private final String productId;
    private final String title;
    private final long unitPrice;
    private final int quantity;

    public OrderItem(String productId, String title, long unitPrice, int quantity) {
        this.productId = productId;
        this.title = title;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getTitle() {
        return title;
    }

    public long getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public long getLineTotal() {
        return unitPrice * quantity;
    }
}
