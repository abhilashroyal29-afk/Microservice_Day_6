package com.microservice.order.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservice.order.dto.OrderResponse;
import com.microservice.order.entity.Order;
import com.microservice.order.exception.UserServiceUnavailableException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final RestTemplate restTemplate;

    @Value("${user.service.url}")
    private String userServiceUrl;

    private final List<Order> orders = new ArrayList<>();

    {
        orders.add(new Order(101L, 1L, "Laptop", 50000));
        orders.add(new Order(102L, 2L, "Mobile", 25000));
        orders.add(new Order(103L, 3L, "Headphones", 3000));
    }

    public OrderResponse getOrder(Long orderId) {

        Order order = orders.stream()
                .filter(o -> o.getOrderId().equals(orderId))
                .findFirst()
                .orElse(null);

        if (order == null) {
        	throw new RuntimeException("Order Not Found");
            
        }

        try {

            Map user = restTemplate.getForObject(
                    userServiceUrl + "/api/users/" + order.getUserId(),
                    Map.class);

            return new OrderResponse(
                    order.getOrderId(),(String)user.get("name"),order.getProduct(),order.getAmount());

        } catch (Exception e) {

            throw new UserServiceUnavailableException(
                    "User Service Unavailable");
        }
    }
}