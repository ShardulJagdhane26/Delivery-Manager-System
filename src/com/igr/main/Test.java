package com.igr.main;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.igr.bean.Dish;
import com.igr.bean.Location;
import com.igr.bean.Order;
import com.igr.service.DominozPizzaDelivery;
import com.igr.service.DominozPizzaDeliveryImpl;

public class Test {
    public static void main(String[] args) {
        DominozPizzaDelivery dpd = new DominozPizzaDeliveryImpl();
        List<Dish> ldish = new ArrayList<>();
        List<Location> locations = new ArrayList<>();
        List<Order> orders = new ArrayList<>();

        // JDBC connection setup
        String url = "jdbc:mysql://localhost:3306/delievrymanagementdb"; // Database URL
        String username = "root"; // Database username
        String password = "root"; // Database password
        
        // Load MySQL JDBC driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL JDBC Driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        // Fetching data (dishes, locations, orders) and processing them using the service methods
        dpd.fetchDataAndProcess(url, username, password, ldish, locations, orders);

        // Displaying populated Dish and Location lists
        System.out.println("Populated Dish List:");
        ldish.forEach(dish -> System.out.println(dish));
        System.out.println("Total Dishes: " + ldish.size());

        System.out.println("\nPopulated Location List:");
        locations.forEach(location -> System.out.println(location));
        System.out.println("Total Locations: " + locations.size());

        // Displaying orders after calculation
        System.out.println("\nOrders after calculation:");
        orders.forEach(order -> System.out.println(order));

        // Handling free delivery eligible orders
        System.out.println("\nFree Delivery Eligible Orders:");
        dpd.freeDelivery(orders, ldish, locations);
    }
}
