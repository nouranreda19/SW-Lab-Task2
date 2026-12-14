
package com.example.orders;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class HttpRestaurantClient implements RestaurantClient {

    private final RestClient restaurantClient;

    public HttpRestaurantClient(
            RestClient.Builder builder,
            @Value("${restaurant.service.url}") String restaurantServiceUrl) {

        this.restaurantClient = builder
                .baseUrl(restaurantServiceUrl)
                .build();
    }

    @Override
    public Double getPrice(String item) {
        return restaurantClient.get()
                .uri("/menu/price?item={item}", item)
                .retrieve()
                .body(Double.class);
    }
}
