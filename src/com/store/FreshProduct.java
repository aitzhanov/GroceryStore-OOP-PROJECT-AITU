package com.store;

public class FreshProduct extends Product {

    private int expirationDays;
    private boolean requiresRefrigeration;

    public FreshProduct(int id, String name, double price, int quantity, int expirationDays, boolean requiresRefrigeration) {
        super(id, name, price, quantity);
        this.expirationDays = expirationDays;
        this.requiresRefrigeration = requiresRefrigeration;
    }

    @Override
    public double calculateFinalPrice() {
        if (expirationDays <= 2) {
            return price * 0.8;
        }
        return price;
    }

    @Override
    public String getDescription() {
        return name + " (Fresh, expires in " + expirationDays + " days)";
    }

    public boolean isExpiringSoon() {
        return expirationDays <= 2;
    }

    public boolean needsRefrigeration() {
        return requiresRefrigeration;
    }
}
