package com.wabi.amazon.swing.model;

import java.time.Instant;

public class Product implements Identifiable {
    private String id;
    private String title;
    private String description;
    private long price;
    private Instant created;

    public Product() {
    }

    public Product(String id, String title, String description, long price, Instant created) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.created = created;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public Instant getCreated() {
        return created;
    }

    public void setCreated(Instant created) {
        this.created = created;
    }
}
