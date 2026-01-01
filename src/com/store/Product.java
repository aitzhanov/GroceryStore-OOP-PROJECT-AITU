package com.store;

public class Product {


    protected int id;
    protected String name;
    protected double price;
    protected int quantity;


    public Product () {
        setId (0);
        setName ("Unknown");
        setPrice (0.0);
        setQuantity (0);
    }


    public Product (int id, String name, double price, int quantity) {
        setId (id);
        setName (name);
        setPrice (price);
        setQuantity (quantity);
    }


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


    public void setId(int id) {
        if (id >= 0) {
            this.id = id;
        }
        else {
            System.out.println("Warning: Id cannot be negative! Setting to 0.");
            this.id = 0;
        }
    }
    public void setName (String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
        else {
            System.out.println("Warning: Name cannot be empty.");
        }
    }
    public void setPrice (double price) {
        if (price >= 0) {
            this.price = price;
        }
        else {
            System.out.println("Warning: Price cannot be negative! Setting to 0.");
            this.price = 0;
        }
    }
    public void setQuantity (int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
        else {
            System.out.println("Warning: Quantity cannot be negative! Setting to 0.");
            this.quantity = 0;
        }
    }


    public boolean isInStock () {
        return quantity > 0;
    }


    public boolean reduceStock (int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity -= amount;
            return true;
        }
        else {
            System.out.println("Warning: Invalid stock reduction amount");
            return false;
        }
    }


    public double calculateFinalPrice() {
        return price;
    }

    public String getDescription() {
        return name + " - " + price + " KZT";
    }


    @Override
    public String toString () {
        return "Product{id" + id +
                ", name ='" + name + '\'' +
                ", price =" + price +
                ", quantity=" + quantity +
                '}';
    }
}