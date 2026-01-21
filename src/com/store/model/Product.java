package com.store.model;

import com.store.exception.InvalidInputException;

public abstract class Product {

    protected int id;
    protected String name;
    protected double price;
    protected int quantity;

    // Constructor with parameters (default constructor not needed anymore)
    public Product(int id, String name, double price, int quantity) {
        setId(id);
        setName(name);
        setPrice(price);
        setQuantity(quantity);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters with EXCEPTIONS (REQUIRED)
    public void setId(int id) {
        if (id < 0) {
            throw new InvalidInputException("Product ID cannot be negative");
        }
        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Product name cannot be empty");
        }
        this.name = name;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new InvalidInputException("Product price cannot be negative");
        }
        this.price = price;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new InvalidInputException("Product quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    // Business logic
    public boolean isInStock() {
        return quantity > 0;
    }

    public void reduceStock(int amount) {
        if (amount <= 0) {
            throw new InvalidInputException("Reduction amount must be positive");
        }
        if (amount > quantity) {
            throw new InvalidInputException("Not enough stock available");
        }
        quantity -= amount;
    }

    // Polymorphism
    public double calculateFinalPrice() {
        return price;
    }

    public String getDescription() {
        return name + " - " + price + " KZT";
    }

    // ABSTRACT METHOD
    public abstract String getCategory();

    @Override
    public String toString() {
        return "Product{id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}
