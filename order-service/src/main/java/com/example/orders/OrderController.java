
package com.example.orders;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/orders")
    public String order(
            @RequestParam String customer,
            @RequestParam String item) {

        return orderService.placeOrder(customer, item);
    }

    @GetMapping("/orders")
    public List<String> getOrders() {
        return orderService.getOrders();
    }
}
