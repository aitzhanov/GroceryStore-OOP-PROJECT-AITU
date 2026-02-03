package com.store.test;

import java.sql.Connection;
import com.store.database.DatabaseConnection;

public class TestConnection {

    public static void main(String[] args) {

        Connection connection = DatabaseConnection.getConnection();

        if (connection != null) {
            System.out.println("Connection test passed!");
            DatabaseConnection.closeConnection(connection);
        } else {
            System.out.println("Connection test failed!Ы");
        }
    }
}
