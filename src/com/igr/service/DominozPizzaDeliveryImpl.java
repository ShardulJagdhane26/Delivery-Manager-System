package com.igr.service;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.igr.bean.Dish;
import com.igr.bean.Location;
import com.igr.bean.Order;

public class DominozPizzaDeliveryImpl implements DominozPizzaDelivery {

    @Override
    public void fetchDataAndProcess(String url, String username, String password, List<Dish> dishs, List<Location> locations, List<Order> orders) {
        // JDBC connection setup and fetching data from the database
        try (Connection connection = DriverManager.getConnection(url, username, password)) {

            // Fetching dish data
            String dishQuery = "SELECT * FROM dish";
            try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(dishQuery)) {
                while (rs.next()) {
                    int dishId = rs.getInt("dishId");
                    String dishName = rs.getString("dishName");
                    double cost = rs.getDouble("cost");
                    double timeToCook = rs.getDouble("timeToCook");
                    Set<Location> locSetOfDish = new HashSet<>(); // Initializing the set for locations
                    
                    // Creating a new Dish object and adding it to the list
                    Dish dish = new Dish(dishId, dishName, cost, timeToCook, locSetOfDish);
                    dishs.add(dish);
                }
            }
            
            // Fetching location data
            String locationQuery = "SELECT * FROM location";
            try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(locationQuery)) {
                while (rs.next()) {
                    int locationCode = rs.getInt("locationCode");
                    int locationDistance = rs.getInt("locationDistance");
                    double locationTime = rs.getDouble("locationTime");
                    
                    // Creating a new Location object and adding it to the list
                    Location location = new Location(locationCode, locationDistance, locationTime);
                    locations.add(location);
                }
            }

            // Calculating locations for dishes
            calculateLocationForDishes(dishs, locations);

            // Fetching orders from the database
            String orderQuery = "SELECT * FROM orders";
            try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(orderQuery)) {
                while (rs.next()) {
                    int orderId = rs.getInt("orderId");
                    int dishId = rs.getInt("dishId");
                    int locationCode = rs.getInt("locationCode");
                    double totalCost = rs.getDouble("totalCost");

                    // Look up the corresponding Dish and Location based on IDs
                    Dish dish = dishs.stream().filter(d -> d.getDishId() == dishId).findFirst().orElse(null);
                    Location location = locations.stream().filter(l -> l.getLocationCode() == locationCode).findFirst().orElse(null);

                    // Creating a new Order object
                    Order order = new Order(dishId, locationCode, totalCost);

                    // If the Dish and Location are found, associate them with the Order (optional step)
                    if (dish != null && location != null) {
                        dish.getLocSetOfDish().add(location); // Adding the location to the Dish
                    }

                    orders.add(order);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void calculateLocationForDishes(List<Dish> dishs, List<Location> locations) {
        // Method to calculate locations to which the dish can be delivered.
        // Concept: cooking time + delivery time must be less than 30 minutes.
        // Locations that satisfy this condition are added to the location set of a specific dish.
        
        for (Dish dish : dishs) {
            for (Location location : locations) {
                if (dish.getTimeToCook() + location.getLocationTime() <= 30) {
                    if (dish.getLocSetOfDish() == null) {
                        dish.setLocSetOfDish(new HashSet<Location>());
                    }
                    dish.getLocSetOfDish().add(location);
                }
                
            }
        }
    }

    @Override
    public void freeDelivery(List<Order> orders, List<Dish> dishs, List<Location> locations) {
        // Free delivery eligibility check: If total cost > 200 and distance < 10
        for (Order ord : orders) {
            Location loc = null;
            for (Location location : locations) {
                if (location.equals(new Location(ord.getLocationCode()))) {
                    loc = location;
                    break;
                }
            }
            if (ord.getTotalCost() > 200 && loc.getLocationDistance() < 10) {
                System.out.println("The order " + ord + " is eligible for free delivery.");
            }
        }
    }
}
