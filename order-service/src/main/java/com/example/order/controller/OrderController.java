package com.example.order.controller;

import com.example.order.entity.Order;
import com.example.order.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService s) {
        this.service = s;
    }

    @PostMapping
    public String create(@RequestBody Order order) {
        System.out.println("order created = " + order);
        return service.createOrder(order);
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable("id") String id) {
        Order order = service.getOrder(id);
        System.out.println("order fetched = " + order);
        return order;
    }
}