package com.pluralsight;
import java.sql.*;

// main class for connecting to and working with the Northwind database
public class NorthwindApp {

    // starting point of the application
    public static void main(String[] args) {

        //database connection details for the local Northwind database
        String url = "jdbc:mysql://localhost:3306/northwind";
        String username = System.getenv("DB_Username");
        String password = System.getenv("DB_PASSWORD");

        // Try connecting to the Northwind database
        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            //confirm that the database connection was successful
            System.out.println("Yay! Connected to the Northwind database!");

            // SQL query to retrieve the name of every product
            String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock From products";

            // execute the query and read through the returned products
            try (Statement statement = connection.createStatement();
                 ResultSet results = statement.executeQuery(query)) {

                // display each product name from the database
                while (results.next()) {
                    System.out.println(
                            results.getInt("ProductID") + " | " +
                            results.getString("ProductName") + " | " +
                            results.getBigDecimal("UnitPrice") + " | " +
                            results.getInt("UnitsInStock")
                    );
                }
            }

        }  catch (SQLException e) {
            // display an error if the database connection fails
            System.out.println("Could not connect to the database. :(");
            e.printStackTrace();
        }

    }
}
