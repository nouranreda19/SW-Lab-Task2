
package com.example.orders;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.HttpClientErrorException;

import java.util.ArrayList;
import java.util.List;

@RestController
public class OrderController {

    private final RestClient restaurantClient;

    private final List<String> orders = new ArrayList<>();

    public OrderController(RestClient.Builder builder) {

        this.restaurantClient = builder
                .baseUrl("http://localhost:8081")
                .build();
    }

    @PostMapping("/orders")
    public String order(
            @RequestParam String customer,
            @RequestParam String item) {

        try {

            Double price = restaurantClient.get()
                    .uri("/menu/price?item={item}", item)
                    .retrieve()
                    .body(Double.class);

            if (price == null) {
                return "Error: Price unavailable";
            }

            orders.add(customer + ":" + item);

            return "Order for " + item
                    + " costs " + price + " EGP";

        } catch (HttpClientErrorException.NotFound e) {

            return "Error: not on the menu";

        }
    }

    @GetMapping("/orders")
    public List<String> getOrders() {
        return orders;
    }
}
