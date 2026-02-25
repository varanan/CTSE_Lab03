package com.sliit.product_service.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private double price;

    private int quantity;

    private String category;

    private boolean available;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime createdAt;

     // Default constructor (required by JPA)
    public Product() {
        this.createdAt = LocalDateTime.now();
    }

     // Constructor without ID
    public Product(String name, String description, double price, int quantity, String category, boolean available) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.available = available;
        this.createdAt = LocalDateTime.now();
    }


    // Getters and Setters

    public Long getId() { return id; }

    public String getName() { return name; }

    public String getDescription() { return description; }

    public double getPrice() { return price; }

    public int getQuantity() { return quantity; }

    public String getCategory() { return category; }

    public boolean isAvailable() { return available; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }

    public void setName(String name) { this.name = name; }

    public void setDescription(String description) { this.description = description; }

    public void setPrice(double price) { this.price = price; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void setCategory(String category) { this.category = category; }

    public void setAvailable(boolean available) { this.available = available; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}