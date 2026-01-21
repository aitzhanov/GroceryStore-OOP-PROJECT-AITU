package com.store.menu;

import com.store.model.*;
import com.store.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuManager implements Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<Product> products = new ArrayList<>();

    @Override
    public void displayMenu() {
        System.out.println("\n===== GROCERY STORE MENU =====");
        System.out.println("1. Add Fresh Product");
        System.out.println("2. Add Frozen Product");
        System.out.println("3. View All Products");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    @Override
    public void run() {
        int choice;

        do {
            displayMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> addFreshProduct();
                    case 2 -> addFrozenProduct();
                    case 3 -> viewProducts();
                    case 0 -> System.out.println("Program finished.");
                    default -> System.out.println("Invalid menu option.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a number.");
                choice = -1;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                choice = -1;
            }

        } while (choice != 0);
    }

    private void addFreshProduct() {
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Expiration days: ");
        int days = Integer.parseInt(scanner.nextLine());

        products.add(new FreshProduct(id, name, price, quantity, days, true));
        System.out.println("Fresh product added successfully.");
    }

    private void addFrozenProduct() {
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Storage temperature: ");
        double temp = Double.parseDouble(scanner.nextLine());

        products.add(new FrozenProduct(id, name, price, quantity, temp, true));
        System.out.println("Frozen product added successfully.");
    }

    private void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product p : products) {
            System.out.println(p.getDescription());
            System.out.println("Category: " + p.getCategory());
            System.out.println("Final price: " + p.calculateFinalPrice());
            System.out.println("----------------------------");
        }
    }
}
