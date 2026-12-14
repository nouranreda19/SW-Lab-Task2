
package com.example.orders;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final RestaurantClient restaurantClient;
    private final List<String> orders = new ArrayList<>();

    public OrderService(RestaurantClient restaurantClient) {
        this.restaurantClient = restaurantClient;
    }

    public String placeOrder(String customer, String item) {

        Double price = restaurantClient.getPrice(item);

        if (price == null) {
            return "Error: not on the menu";
        }

        orders.add(customer + ":" + item);

        return "Order for " + item
                + " costs " + price + " EGP";
    }

    public List<String> getOrders() {
        return new ArrayList<>(orders);
    }
}
