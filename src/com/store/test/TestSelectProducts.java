package com.store.test;

import com.store.database.ProductDAO;

public class TestSelectProducts {

    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        dao.getAllProducts();
    }
}