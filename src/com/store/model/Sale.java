package com.store.model;

import com.store.exception.InvalidInputException;

public class Sale {

    private int saleId;
    private Product product;
    private Customer customer;
    private int quantity;

    public Sale(int saleId, Product product, Customer customer, int quantity) {
        setSaleId(saleId);
        setProduct(product);
        setCustomer(customer);
        setQuantity(quantity);
    }

    // Getters
    public int getSaleId() {
        return saleId;
    }

    public Product getProduct() {
        return product;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters with EXCEPTIONS (REQUIRED)
    public void setSaleId(int saleId) {
        if (saleId <= 0) {
            throw new InvalidInputException("Sale ID must be positive");
        }
        this.saleId = saleId;
    }

    public void setProduct(Product product) {
        if (product == null) {
            throw new InvalidInputException("Product cannot be null");
        }
        this.product = product;
    }

    public void setCustomer(Customer customer) {
        if (customer == null) {
            throw new InvalidInputException("Customer cannot be null");
        }
        this.customer = customer;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new InvalidInputException("Quantity must be greater than zero");
        }
        this.quantity = quantity;
    }

    // Business logic
    public double calculateTotalPrice() {
        return product.calculateFinalPrice() * quantity;
    }

    public void processSale() {
        double total = calculateTotalPrice();

        // 1️⃣ Check customer balance FIRST
        if (!customer.canAfford(total)) {
            throw new InvalidInputException("Customer cannot afford this purchase");
        }

        // Reduce stock SECOND
        product.reduceStock(quantity);

        // Take payment LAST
        customer.pay(total);
    }

    @Override
    public String toString() {
        return "Sale{" +
                "saleId=" + saleId +
                ", product=" + product.getName() +
                ", customer=" + customer.getName() +
                ", quantity=" + quantity +
                '}';
    }
}
