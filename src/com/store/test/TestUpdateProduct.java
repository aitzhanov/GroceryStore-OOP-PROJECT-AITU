package com.store.test;

import com.store.database.ProductDAO;
import com.store.model.FreshProduct;
import com.store.model.Product;

public class TestUpdateProduct {

    public static void main(String[] args) {

        Product product = new FreshProduct(
                0,
                "Milk 2.5%",
                480.0,
                20,
                3,
                true
        );

        ProductDAO dao = new ProductDAO();
        dao.updateProduct(product, "Fresh");
    }
}
