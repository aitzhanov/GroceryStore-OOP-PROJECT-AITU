package com.store.database;

import com.store.model.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import com.store.model.FreshProduct;
import com.store.model.FrozenProduct;
import java.util.List;
import java.util.ArrayList;

public class ProductDAO {

    public void insertProduct(Product product, String category) {

        String sql = "INSERT INTO products (name, price, quantity, category) VALUES (?, ?, ?, ?)";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getQuantity());
            statement.setString(4, category);

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Product inserted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Insert failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }

    public void getAllProducts() {

        String sql = "SELECT * FROM products";
        Connection connection = DatabaseConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("\n--- ALL PRODUCTS FROM DATABASE ---");

            while (resultSet.next()) {

                int id = resultSet.getInt("product_id");
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                int quantity = resultSet.getInt("quantity");
                String category = resultSet.getString("category");

                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Price: " + price);
                System.out.println("Quantity: " + quantity);
                System.out.println("Category: " + category);
                System.out.println("---------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Select failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }

    public boolean updateProduct(Product product, String category) {

        String sql = "UPDATE products SET name = ?, price = ?, quantity = ?, category = ? " +
                "WHERE product_id = ?";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) {
            return false;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getQuantity());
            statement.setString(4, category);
            statement.setInt(5, product.getId()); // WHERE condition

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Product updated: " + product.getName());
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Update failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return false;
    }

    public Product getProductById(int productId) {

        String sql = "SELECT * FROM products WHERE product_id = ?";
        Connection connection = DatabaseConnection.getConnection();

        if (connection == null) return null;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");
                String category = rs.getString("category");

                if (category.equalsIgnoreCase("Fresh")) {
                    return new FreshProduct(
                            productId, name, price, quantity,
                            3, true
                    );
                } else {
                    return new FrozenProduct(
                            productId, name, price, quantity,
                            -18, true
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return null;
    }

    public boolean deleteProduct(int productId) {

        String sql = "DELETE FROM products WHERE product_id = ?";
        Connection connection = DatabaseConnection.getConnection();

        if (connection == null) {
            return false;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);
            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Product deleted (ID: " + productId + ")");
                return true;
            } else {
                System.out.println("No product found with ID: " + productId);
            }

        } catch (SQLException e) {
            System.out.println("Delete failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return false;
    }

    public List<Product> searchByName(String name) {

        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE name ILIKE ? ORDER BY name";
        Connection connection = DatabaseConnection.getConnection();

        if (connection == null) {
            return products;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            // % = wildcard for partial match
            statement.setString(1, "%" + name + "%");
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                int id = resultSet.getInt("product_id");
                String productName = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                int quantity = resultSet.getInt("quantity");
                String category = resultSet.getString("category");

                Product product;

                // Polymorphism based on category
                if (category.equalsIgnoreCase("Fresh")) {
                    product = new FreshProduct(
                            id, productName, price, quantity,
                            3, true
                    );
                } else {
                    product = new FrozenProduct(
                            id, productName, price, quantity,
                            -18, true
                    );
                }

                products.add(product);
            }

            System.out.println("Found " + products.size() + " product(s).");

        } catch (SQLException e) {
            System.out.println("Search failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return products;
    }

    public List<Product> searchByPriceRange(double minPrice, double maxPrice) {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products " +
                "WHERE price BETWEEN ? AND ? " +
                "ORDER BY price DESC";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) {
            return products;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, minPrice);
            statement.setDouble(2, maxPrice);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                int id = resultSet.getInt("product_id");
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                int quantity = resultSet.getInt("quantity");
                String category = resultSet.getString("category");

                Product product;

                if (category.equalsIgnoreCase("Fresh")) {
                    product = new FreshProduct(
                            id, name, price, quantity,
                            3, true
                    );
                } else {
                    product = new FrozenProduct(
                            id, name, price, quantity,
                            -18, true
                    );
                }

                products.add(product);
            }

            System.out.println("Found " + products.size() + " product(s).");

        } catch (SQLException e) {
            System.out.println("Search failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return products;
    }

    public List<Product> searchByMinPrice(double minPrice) {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products " +
                "WHERE price >= ? " +
                "ORDER BY price DESC";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) {
            return products;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, minPrice);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                int id = resultSet.getInt("product_id");
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                int quantity = resultSet.getInt("quantity");
                String category = resultSet.getString("category");

                Product product;

                if (category.equalsIgnoreCase("Fresh")) {
                    product = new FreshProduct(
                            id, name, price, quantity,
                            3, true
                    );
                } else {
                    product = new FrozenProduct(
                            id, name, price, quantity,
                            -18, true
                    );
                }

                products.add(product);
            }

            System.out.println("Found " + products.size() + " product(s).");

        } catch (SQLException e) {
            System.out.println("Search failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return products;
    }

    public void getProductsByCategory(String category) {

        String sql = "SELECT * FROM products WHERE category = ?";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, category);
            ResultSet resultSet = statement.executeQuery();

            System.out.println("\n--- " + category.toUpperCase() + " PRODUCTS ---");

            boolean found = false;

            while (resultSet.next()) {
                found = true;

                int id = resultSet.getInt("product_id");
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                int quantity = resultSet.getInt("quantity");

                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Price: " + price);
                System.out.println("Quantity: " + quantity);
                System.out.println("----------------------------");
            }

            if (!found) {
                System.out.println("No products found in this category.");
            }

            resultSet.close();

        } catch (SQLException e) {
            System.out.println("Failed to load products by category.");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }

    public List<Product> getAllProductsAsList() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return products;

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                int id = resultSet.getInt("product_id");
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                int quantity = resultSet.getInt("quantity");
                String category = resultSet.getString("category");

                Product product;

                if ("Fresh".equalsIgnoreCase(category)) {
                    product = new FreshProduct(
                            id, name, price, quantity,
                            3, true
                    );
                } else {
                    product = new FrozenProduct(
                            id, name, price, quantity,
                            -18, true
                    );
                }

                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println("Failed to load products for polymorphism demo.");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return products;
    }
}