package com.store.model;

import com.store.exception.InvalidInputException;

public class FrozenProduct extends Product {

    private double storageTemperature;
    private boolean needsFreezer;

    public FrozenProduct(int id, String name, double price, int quantity,
                         double storageTemperature, boolean needsFreezer) {
        super(id, name, price, quantity);
        setStorageTemperature(storageTemperature);
        this.needsFreezer = needsFreezer;
    }

    public void setStorageTemperature(double storageTemperature) {
        if (storageTemperature > 0) {
            throw new InvalidInputException("Storage temperature for frozen products must be 0 or below");
        }
        this.storageTemperature = storageTemperature;
    }

    public double getStorageTemperature() {
        return storageTemperature;
    }

    public boolean requiresFreezer() {
        return needsFreezer;
    }

    @Override
    public double calculateFinalPrice() {
        // Extra cost for freezer usage (shows polymorphism)
        return needsFreezer ? price * 1.05 : price;
    }

    @Override
    public String getDescription() {
        return name + " (Frozen, " + storageTemperature + "°C)";
    }

    // Abstract method implementation
    @Override
    public String getCategory() {
        return "Frozen Product";
    }
}
