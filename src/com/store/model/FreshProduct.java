package com.store.model;

import com.store.exception.InvalidInputException;

public class FreshProduct extends Product implements Discountable {

    private int expirationDays;
    private boolean requiresRefrigeration;

    public FreshProduct(int id, String name, double price, int quantity,
                        int expirationDays, boolean requiresRefrigeration) {
        super(id, name, price, quantity);
        setExpirationDays(expirationDays);
        this.requiresRefrigeration = requiresRefrigeration;
    }

    public void setExpirationDays(int expirationDays) {
        if (expirationDays < 0) {
            throw new InvalidInputException("Expiration days cannot be negative");
        }
        this.expirationDays = expirationDays;
    }

    public int getExpirationDays() {
        return expirationDays;
    }

    public boolean needsRefrigeration() {
        return requiresRefrigeration;
    }

    public boolean isExpiringSoon() {
        return expirationDays <= 2;
    }

    // From extra interface
    @Override
    public double applyDiscount() {
        return isExpiringSoon() ? price * 0.8 : price;
    }

    @Override
    public double calculateFinalPrice() {
        return applyDiscount();
    }

    @Override
    public String getDescription() {
        return name + " (Fresh, expires in " + expirationDays + " days)";
    }

    // Abstract method implementation
    @Override
    public String getCategory() {
        return "Fresh Product";
    }
}
