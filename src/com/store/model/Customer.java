package com.store.model;

import com.store.exception.InvalidInputException;

public class Customer {

    private int id;
    private String name;
    private String email;
    private double balance;

    // Constructor
    public Customer(int id, String name, String email, double balance) {
        setId(id);
        setName(name);
        setEmail(email);
        setBalance(balance);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getBalance() {
        return balance;
    }

    // Setters with EXCEPTIONS (REQUIRED)
    public void setId(int id) {
        if (id < 0) {
            throw new InvalidInputException("Customer ID cannot be negative");
        }
        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Customer name cannot be empty");
        }
        this.name = name;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidInputException("Customer email cannot be empty");
        }
        this.email = email;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            throw new InvalidInputException("Customer balance cannot be negative");
        }
        this.balance = balance;
    }

    // Business logic
    public boolean canAfford(double amount) {
        if (amount < 0) {
            throw new InvalidInputException("Amount must be positive");
        }
        return balance >= amount;
    }

    public void pay(double amount) {
        if (!canAfford(amount)) {
            throw new InvalidInputException("Insufficient balance");
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return "Customer{id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", balance=" + balance +
                '}';
    }
}
