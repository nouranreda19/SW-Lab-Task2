
package com.example.restaurant;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menu")
public class RestaurantController {

    private final MenuService menuService;

    public RestaurantController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/price")
    public Double price(@RequestParam String item) {
        return menuService.getPrice(item);
    }
}
