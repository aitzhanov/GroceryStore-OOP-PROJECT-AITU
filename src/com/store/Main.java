package com.store;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Product> products = new ArrayList<>();
    private static ArrayList<Customer> customers = new ArrayList<>();
    private static ArrayList<Sale> sales = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);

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


        products.add(new Product(1, "Soap", 500, 20));
        products.add(new FreshProduct(2, "Milk", 500, 10, 2, true));
        products.add(new FrozenProduct(3, "Ice Cream", 900, 15, -18, true));

        customers.add(new Customer(101, "Connor", "connor@gmail.com", 5000));
        customers.add(new Customer(102, "Jane", "jane@gmail.com", 3000));

        Sale sale1 = new Sale(5001, products.get(0), customers.get(0), 2);
        sales.add(sale1);

        int choice;
        do {
            displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addParentProduct();          // ✅ Add Parent Object
                    pause();
                    break;
                case 2:
                    addFreshProduct();
                    pause();
                    break;
                case 3:
                    addFrozenProduct();
                    pause();
                    break;
                case 4:
                    viewAllProducts();
                    pause();
                    break;
                case 5:
                    demonstratePolymorphism();
                    pause();
                    break;
                case 6:
                    viewFrozenProductsOnly();
                    pause();
                    break;
                case 0:
                    System.out.println("\nThank you for using Grocery Store System 👋");
                    break;

                default:
                    System.out.println("\nInvalid choice!");
                    pause();
            }
        } while (choice != 0);
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("        GROCERY STORE SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Product (Parent)");
        System.out.println("2. Add Fresh Product");
        System.out.println("3. Add Frozen Product");
        System.out.println("4. View All Products (Polymorphic)");
        System.out.println("5. Demonstrate Polymorphism");
        System.out.println("6. View Frozen Products Only");
        System.out.println("0. Exit");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

    private static void addProduct() {

        System.out.println("\n--- ADD PRODUCT ---");

        System.out.print("Enter product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        System.out.print("Enter price (KZT): ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        Product product = new Product(id, name, price, quantity);
        products.add(product);

        System.out.println("\nProduct added successfully! ✅");
    }

    private static void addParentProduct() {
        System.out.println("\n--- ADD PRODUCT (PARENT) ---");

        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        products.add(new Product(id, name, price, quantity));
        System.out.println("Parent product added ✅");
    }

    private static void addFreshProduct() {
        System.out.println("\n--- ADD FRESH PRODUCT ---");

        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Expiration days: ");
        int expirationDays = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Requires refrigeration (true/false): ");
        boolean fridge = scanner.nextBoolean();
        scanner.nextLine();

        products.add(new FreshProduct(
                id, name, price, quantity,
                expirationDays, fridge
        ));

        System.out.println("Fresh product added ✅");
    }

    private static void addFrozenProduct() {
        System.out.println("\n--- ADD FROZEN PRODUCT ---");

        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Storage temperature: ");
        double temp = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Needs freezer (true/false): ");
        boolean freezer = scanner.nextBoolean();
        scanner.nextLine();

        products.add(new FrozenProduct(
                id, name, price, quantity,
                temp, freezer
        ));

        System.out.println("Frozen product added ✅");
    }

    private static void viewAllProducts() {

        System.out.println("\n========================================");
        System.out.println("          ALL PRODUCTS");
        System.out.println("========================================");

        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }

        System.out.println("Total products: " + products.size());
        System.out.println();

        for (int i = 0; i < products.size(); i++) {

            Product p = products.get(i);

            System.out.println((i + 1) + ". " + p.getName() +
                    " - " + String.format("%.2f", p.getPrice()) + " KZT");
            System.out.println("   Quantity: " + p.getQuantity());
            System.out.println("   In stock: " + (p.isInStock() ? "Yes ✅" : "No ❌"));
            System.out.println();
        }
    }

    private static void addCustomer() {

        System.out.println("\n--- ADD CUSTOMER ---");

        System.out.print("Enter customer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter balance (points): ");
        double balance = scanner.nextDouble();
        scanner.nextLine();
        Customer customer = new Customer(id, name, phone, balance);
        customers.add(customer);

        System.out.println("\nCustomer added successfully! ✅");
    }

    private static void viewAllCustomers() {
        System.out.println("========================================");
        System.out.println("            ALL CUSTOMERS");
        System.out.println("========================================");

        for (Customer c : customers) {
            System.out.println("ID: " + c.getId());
            System.out.println("Name: " + c.getName());
            System.out.println("Email: " + c.getEmail());
            System.out.println("Balance: " + c.getBalance() + " KZT");
            System.out.println("----------------------------------------");
        }
    }

    private static void addSale() {

        System.out.println("\n--- ADD SALE ---");

        if (products.isEmpty() || customers.isEmpty()) {
            System.out.println("Cannot create sale. No products or customers.");
            return;
        }

        System.out.println("\nSelect product:");
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i).getName() +
                    " (Price: " + products.get(i).getPrice() +
                    ", Stock: " + products.get(i).getQuantity() + ")");
        }

        System.out.print("Enter product number: ");
        int productIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (productIndex < 0 || productIndex >= products.size()) {
            System.out.println("Invalid product selection.");
            return;
        }

        System.out.println("\nSelect customer:");
        for (int i = 0; i < customers.size(); i++) {
            System.out.println((i + 1) + ". " + customers.get(i).getName() +
                    " (Balance: " + customers.get(i).getBalance() + ")");
        }

        System.out.print("Enter customer number: ");
        int customerIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (customerIndex < 0 || customerIndex >= customers.size()) {
            System.out.println("Invalid customer selection.");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        Sale sale = new Sale(
                sales.size() + 1,
                products.get(productIndex),
                customers.get(customerIndex),
                quantity
        );

        if (sale.processSale()) {
            sales.add(sale);
            System.out.println("\nSale completed successfully! ✅");
            System.out.println("Total price: " + sale.calculateTotalPrice());
        } else {
            System.out.println("\nSale failed ❌ (not enough stock or balance)");
        }
    }

    private static void viewAllSales() {

        System.out.println("\n========================================");
        System.out.println("            ALL SALES");
        System.out.println("========================================");

        if (sales.isEmpty()) {
            System.out.println("No sales found.");
            return;
        }

        for (Sale s : sales) {
            System.out.println("Sale ID: " + s.getSaleId());
            System.out.println("Product: " + s.getProduct().getName());
            System.out.println("Customer: " + s.getCustomer().getName());
            System.out.println("Quantity: " + s.getQuantity());
            System.out.println("Total: " + s.calculateTotalPrice());
            System.out.println("----------------------------------------");
        }
    }

    private static void demonstratePolymorphism() {
        System.out.println("\n=== POLYMORPHISM DEMO ===");

        for (Product p : products) {
            System.out.println(p.getDescription());
            System.out.println("Final price: " + p.calculateFinalPrice());
            System.out.println("----------------------------------------");
        }
    }

    private static void viewFrozenProductsOnly() {
        System.out.println("\n=== FROZEN PRODUCTS ONLY ===");

        for (Product p : products) {

            if (p instanceof FrozenProduct) {

                FrozenProduct fp = (FrozenProduct) p;

                System.out.println(fp.getDescription());
                if (fp.requiresFreezer()) {
                    System.out.println("⚠ Must be stored in freezer!");
                }
                System.out.println("----------------------------------------");
            }
        }
    }

    private static void pause() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}