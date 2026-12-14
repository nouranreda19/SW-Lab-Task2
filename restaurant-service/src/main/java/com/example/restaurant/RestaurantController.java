
package com.example.restaurant;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/menu")
public class RestaurantController {

    private final Map<String, Double> menuPrices =
            new HashMap<>(Map.of(
                    "pizza", 120.0,
                    "burger", 90.0
            ));

    @GetMapping("/price")
    public Double price(@RequestParam String item) {

        Double price = menuPrices.get(item.toLowerCase());

        if (price == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Item not on the menu"
            );
        }

        return price;
    }
}
