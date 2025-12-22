package com.store;

public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to the Grocery Store Management System");
        System.out.println("------------------------------------------------");

        System.out.println("This system is designed to manage Grocery Store");
        System.out.println("It will help track products, customers, and sales");
        System.out.println("The system aims to simplify daily store operations");
        System.out.println();

        System.out.println("Main features will be:");
        System.out.println("- Product inventory management");
        System.out.println("- Customer information handling");
        System.out.println("- Sales and order processing");

        System.out.println();
        System.out.println("Developed by Alikhan Aitzhanov, BDA 2513");
        System.out.println("Course: Object-Oriented Programming");
        System.out.println();


        Product bread = new Product (1, "Bread", 200, 15);
        Product milk = new Product (2, "Milk", 500, 12);
        Customer customer1 = new Customer (101, "Connor", "connor@gmail.com", 5000);

        Product unknownProduct = new Product ();
        Customer unknownCustomer = new Customer ();

        Sale sale1 = new Sale (5001, milk, customer1, 2);

        System.out.println("\nProcessing sale...");
        boolean saleResult = sale1.processSale();
        if (saleResult) {
            System.out.println("Sale successful!");
            System.out.println("Total price: " + sale1.calculateTotalPrice());
        } else {
            System.out.println("Sale failed!");
        }
        System.out.println();


        System.out.println("--- Printing objects using toString()\n");

        System.out.println(bread);
        System.out.println(milk);
        System.out.println(customer1);
        System.out.println(unknownProduct);
        System.out.println(unknownCustomer);
        System.out.println(sale1);


        System.out.println("\n--- Demonstrating Getters\n");
        System.out.println("Bread name: " + bread.getName());
        System.out.println("Milk price: " + milk.getPrice());
        System.out.println("Customer balance: " + customer1.getBalance());
        System.out.println("Sale quantity: " + sale1.getQuantity());


        System.out.println("\n--- Demonstrating Setters\n");
        bread.setPrice(180);
        milk.setQuantity(8);
        customer1.setBalance(17000);

        System.out.println("Updated bread price: " + bread.getPrice());
        System.out.println("Updated milk stock: " + milk.getQuantity());
        System.out.println("Updated customer balance: " + customer1.getBalance());


        System.out.println("\n--- Demonstrating LOGIC METHODS\n");
        System.out.println("Is bread in stock? " + bread.isInStock());
        System.out.println("Can customer afford 1000 tenge? " + customer1.canAfford(5));

        System.out.println("\n>>> Final state of objects\n");
        System.out.println(milk);
        System.out.println(customer1);

        System.out.println("\n====================================");
        System.out.println(" Program finished successfully ✔");
    }
}