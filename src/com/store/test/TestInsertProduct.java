package com.store.test;

import com.store.database.ProductDAO;
import com.store.model.Product;
import com.store.model.FreshProduct;

public class TestInsertProduct {

    public static void main(String[] args) {

        // Create product object
        Product product = new FreshProduct(
                0,
                "Milk",
                450.0,
                10,
                3,
                true
        );

        // Insert into database
        ProductDAO dao = new ProductDAO();
        dao.insertProduct(product, "Fresh");

    }
}
