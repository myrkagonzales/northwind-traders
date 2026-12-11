package com.pluralsight;
import java.sql.*;
import java.util.Scanner;

// main class for connecting to and working with the Northwind database
public class NorthwindApp {

    // starting point of the application
    public static void main(String[] args) {

        //database connection details for the local Northwind database
        String url = "jdbc:mysql://localhost:3306/northwind";
        String username = System.getenv("DB_Username");
        String password = System.getenv("DB_PASSWORD");

        // Try connecting to the Northwind database
        try (Scanner mGScanner = new Scanner(System.in);
                     Connection connection = DriverManager.getConnection(url, username, password)) {
            //confirm that the database connection was successful
            System.out.println("Yay! Connected to the Northwind database!");

            // show the user which database information they can view
            System.out.println("\nPlease select one of the following: ");
            System.out.println("1) Display all products");
            System.out.println("2) Display all customers");
            System.out.println("0) Exit");
            System.out.println("Select an option: ");

            // read the option entered by the user
            int choice = mGScanner.nextInt();

            // decide what to display based on the user's menu choice
        switch (choice) {
            case 1:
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
            break;

            case 2:
                // retrieve customer information, organized by country
                String customerQuery = "SELECT ContactName, CompanyName, City, Country, Phone " +
                                        "FROM customers ORDER BY Country";
                // execute the query and read through the returned customers.
                try (Statement statement = connection.createStatement();
                    ResultSet results = statement.executeQuery(customerQuery)) {
                    // display each customer's information
                    while (results.next()) {
                        System.out.println(
                                results.getString("ContactName") + " | " +
                                results.getString("CompanyName") + " | " +
                                results.getString("City") + " | " +
                                results.getString("Country") + " | " +
                                results.getString("Phone") + " | "
                        );
                    }
                }
                break;
            case 0:
                System.out.println("Goodbye!");
                break;

            default:
                System.out.println("Invalid option. Please try again.");
                break;
        }


        }  catch (SQLException e) {
            // display an error if the database connection fails
            System.out.println("Could not connect to the database. :(");
            e.printStackTrace();
        }

    }
}
