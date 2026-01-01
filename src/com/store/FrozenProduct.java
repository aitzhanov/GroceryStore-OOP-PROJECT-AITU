package com.store;

public class FrozenProduct extends Product {

    private double storageTemperature;
    private boolean needsFreezer;

    public FrozenProduct(int id, String name, double price, int quantity, double storageTemperature, boolean needsFreezer) {
        super(id, name, price, quantity);
        this.storageTemperature = storageTemperature;
        this.needsFreezer = needsFreezer;
    }

    @Override
    public double calculateFinalPrice() {
        return price * 1;
    }

    @Override
    public String getDescription() {
        return name + " (Frozen, " + storageTemperature + "°C)";
    }

    public boolean requiresFreezer() {
        return needsFreezer;
    }

    public double getStorageTemperature() {
        return storageTemperature;
    }
}
