package com.store.menu;
import com.store.model.*;
import com.store.exception.InvalidInputException;
import java.util.ArrayList;
import java.util.Scanner;
import com.store.database.ProductDAO;
import java.util.List;
import java.util.ArrayList;


public class MenuManager implements Menu {

    private final ProductDAO productDAO = new ProductDAO();
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void displayMenu() {
        System.out.println("\n===== GROCERY STORE MENU (WEEK 8) =====");
        System.out.println("--- PRODUCT MANAGEMENT -------");
        System.out.println("1. Add Fresh Product");
        System.out.println("2. Add Frozen Product");
        System.out.println("3. View All Products");
        System.out.println("4. View Fresh Products Only");
        System.out.println("5. View Frozen Products Only");
        System.out.println("6. Update Product");              // NEW (Week 8)
        System.out.println("7. Delete Product");
        System.out.println("--- SEARCH & FILTER -------");
        System.out.println("8. Search Product by Name");      // NEW (Week 8)
        System.out.println("9. Search Product by Price Range");// NEW (Week 8)
        System.out.println("10. Products with Price >= X");   // NEW (Week 8)
        System.out.println("--- DEMO & OTHER    -------");
        System.out.println("11. Polymorphism Demo");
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
                    case 4 -> viewFreshProducts();
                    case 5 -> viewFrozenProducts();
                    case 6 -> updateProduct();
                    case 7 -> deleteProduct();
                    case 8 -> searchProductByName();
                    case 9 -> searchProductByPriceRange();
                    case 10 -> searchProductByMinPrice();
                    case 11 -> demonstratePolymorphism();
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

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Expiration days: ");
        int days = Integer.parseInt(scanner.nextLine());

        Product product = new FreshProduct(
                0, name, price, quantity, days, true
        );

        productDAO.insertProduct(product, "Fresh");
    }


    private void addFrozenProduct() {

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Storage temperature: ");
        double temperature = Double.parseDouble(scanner.nextLine());

        Product product = new FrozenProduct(
                0, name, price, quantity, temperature, true
        );

        productDAO.insertProduct(product, "Frozen");

        System.out.println("Frozen product added successfully.");
    }


    private void updateProduct() {

        System.out.print("Enter Product ID to update: ");
        int productId = Integer.parseInt(scanner.nextLine());

        // 1. Load current data from database
        Product existingProduct = productDAO.getProductById(productId);

        if (existingProduct == null) {
            System.out.println(" No product found with ID: " + productId);
            return;
        }

        // 2. Display current info
        System.out.println("\nCurrent Product Info:");
        System.out.println(existingProduct.getDescription());
        System.out.println("Price: " + existingProduct.getPrice());
        System.out.println("Quantity: " + existingProduct.getQuantity());

        // 3. Get new values (Enter = keep current)
        System.out.print("New Name [" + existingProduct.getName() + "]: ");
        String newName = scanner.nextLine();
        if (newName.trim().isEmpty()) {
            newName = existingProduct.getName();
        }

        System.out.print("New Price [" + existingProduct.getPrice() + "]: ");
        String priceInput = scanner.nextLine();
        double newPrice = priceInput.trim().isEmpty()
                ? existingProduct.getPrice()
                : Double.parseDouble(priceInput);

        System.out.print("New Quantity [" + existingProduct.getQuantity() + "]: ");
        String qtyInput = scanner.nextLine();
        int newQuantity = qtyInput.trim().isEmpty()
                ? existingProduct.getQuantity()
                : Integer.parseInt(qtyInput);

        // 4. Create updated object (POLYMORPHISM)
        Product updatedProduct;

        if (existingProduct instanceof FreshProduct) {
            updatedProduct = new FreshProduct(
                    productId,
                    newName,
                    newPrice,
                    newQuantity,
                    3,
                    true
            );
            productDAO.updateProduct(updatedProduct, "Fresh");
        } else {
            updatedProduct = new FrozenProduct(
                    productId,
                    newName,
                    newPrice,
                    newQuantity,
                    -18,
                    true
            );
            productDAO.updateProduct(updatedProduct, "Frozen");
        }
    }


    private void viewProducts() {
        productDAO.getAllProducts();
    }

    private void viewFreshProducts() {
        productDAO.getProductsByCategory("Fresh");
    }

    private void viewFrozenProducts() {
        productDAO.getProductsByCategory("Frozen");
    }



    private void deleteProduct() {

        System.out.print("Enter Product ID to delete: ");
        int productId = Integer.parseInt(scanner.nextLine());

        // 1. Load product from database
        Product product = productDAO.getProductById(productId);

        if (product == null) {
            System.out.println("No product found with ID: " + productId);
            return;
        }

        // 2. Show what will be deleted
        System.out.println("\nProduct to delete:");
        System.out.println(product.getDescription());
        System.out.println("Price: " + product.getPrice());
        System.out.println("Quantity: " + product.getQuantity());

        // 3. Ask for confirmation
        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine();

        // 4. Delete only if confirmed
        if (confirmation.equalsIgnoreCase("yes")) {
            productDAO.deleteProduct(productId);
        } else {
            System.out.println("Deletion cancelled.");
        }
    }


    private void searchProductByName() {

        System.out.print("Enter product name to search: ");
        String name = scanner.nextLine();

        List<Product> results = productDAO.searchByName(name);

        if (results.isEmpty()) {
            System.out.println("No products found.");
            return;
        }

        System.out.println("\n--- SEARCH RESULTS ---");

        for (Product p : results) {
            System.out.println(p.getDescription());
            System.out.println("Price: " + p.getPrice());
            System.out.println("Quantity: " + p.getQuantity());
            System.out.println("---------------------");
        }
    }


    private void searchProductByPriceRange() {

        System.out.print("Enter minimum price: ");
        double minPrice = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter maximum price: ");
        double maxPrice = Double.parseDouble(scanner.nextLine());

        List<Product> results = productDAO.searchByPriceRange(minPrice, maxPrice);

        if (results.isEmpty()) {
            System.out.println("No products found in this price range.");
            return;
        }

        System.out.println("\n--- PRODUCTS IN PRICE RANGE ---");

        for (Product p : results) {
            System.out.println(p.getDescription());
            System.out.println("Price: " + p.getPrice());
            System.out.println("Quantity: " + p.getQuantity());
            System.out.println("------------------------------");
        }
    }


    private void searchProductByMinPrice() {

        System.out.print("Enter minimum price: ");
        double minPrice = Double.parseDouble(scanner.nextLine());

        List<Product> results = productDAO.searchByMinPrice(minPrice);

        if (results.isEmpty()) {
            System.out.println("No products found with price >= " + minPrice);
            return;
        }

        System.out.println("\n--- PRODUCTS WITH MINIMUM PRICE ---");

        for (Product p : results) {
            System.out.println(p.getDescription());
            System.out.println("Price: " + p.getPrice());
            System.out.println("Quantity: " + p.getQuantity());
            System.out.println("------------------------------");
        }
    }

    private void demonstratePolymorphism() {

        List<Product> products = productDAO.getAllProductsAsList();

        System.out.println("\n=== POLYMORPHISM DEMO ===");

        for (Product p : products) {
            System.out.println(p.getDescription());
            System.out.println("Final price: " + p.calculateFinalPrice());
            System.out.println("------------------------");
        }
    }
}