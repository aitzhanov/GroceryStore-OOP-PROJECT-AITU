package com.store;

public class Customer {


    private int id;
    private String name;
    private String email;
    private double balance;


    public Customer() {
        setId (0);
        setName ("Unknown");
        setEmail ("Unknown");
        setBalance (0.0);
    }


    public Customer (int id, String name, String email, double balance) {
        setId (id);
        setName (name);
        setEmail (email);
        setBalance (balance);
    }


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


    public void setId(int id) {
        if (id >= 0) {
            this.id = id;
        }
        else {
            System.out.println("Warning: Id cannot be negative! Setting to 0.");
            this.id = 0;
        }
    }
    public void setName(String name) {
        if (name != null && name.trim().isEmpty()) {
            this.name = name;
        }
        else {
            System.out.println("Warning: Name cannot be empty.");
        }
    }
    public void setEmail(String email) {
        if (email != null && email.trim().isEmpty()) {
            this.email = email;
        }
        else {
            System.out.println("Warning: Email cannot be empty.");
        }
    }
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
        else {
            System.out.println("Warning: Balance cannot be negative! Setting to 0.");
            this.balance = 0;
        }
    }


    public boolean canAfford (double amount) {
          if (amount < 0) {
              System.out.println("Warning: Invalid amount.");
              return false;
          }
          return balance >= amount;
    }


    public void pay (double amount) {
        if (canAfford(amount)) {
            balance -= amount;
        }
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
