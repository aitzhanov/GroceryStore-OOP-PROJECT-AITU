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


        products.add(new Product(1, "Bread", 200, 15));
        products.add(new Product(2, "Milk", 500, 12));
        products.add(new Product(3, "Eggs", 900, 20));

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
                    addProduct();
                    pause();
                    break;
                case 2:
                    viewAllProducts();
                    pause();
                    break;
                case 3:
                    addCustomer();
                    pause();
                    break;
                case 4:
                    viewAllCustomers();
                    pause();
                    break;
                case 5:
                    addSale();
                    pause();
                    break;
                case 6:
                    viewAllSales();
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
        System.out.println("========================================");
        System.out.println("        GROCERY STORE SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Product");
        System.out.println("2. View All Products");
        System.out.println("3. Add Customer");
        System.out.println("4. View All Customers");
        System.out.println("5. Add Order");
        System.out.println("6. View All Orders");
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
    private static void pause() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}