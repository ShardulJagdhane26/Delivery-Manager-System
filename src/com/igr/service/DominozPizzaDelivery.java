package com.igr.service;

import java.util.List;
import com.igr.bean.Dish;
import com.igr.bean.Location;
import com.igr.bean.Order;

public interface DominozPizzaDelivery {

    // Method to fetch data from the database and process it
    void fetchDataAndProcess(String url, String username, String password, List<Dish> dishs, List<Location> locations, List<Order> orders);
    
    // Method to calculate locations for which dishes can be delivered
    void calculateLocationForDishes(List<Dish> dishs, List<Location> locations);
    
    // Method to check if any orders are eligible for free delivery
    void freeDelivery(List<Order> orders, List<Dish> dishs, List<Location> locations);
}
