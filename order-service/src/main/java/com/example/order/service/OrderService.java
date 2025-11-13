package com.example.order.service;

import com.example.common.events.OrderCreatedEvent;
import com.example.order.entity.Order;
import com.example.order.repository.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final OrderRepository repo;

    public OrderService(KafkaTemplate<String, Object> kt, OrderRepository r) {
        this.kafkaTemplate = kt;
        this.repo = r;
    }

    public String createOrder(Order order) {
        String id = UUID.randomUUID().toString();
        order.setId(id);
        order.setStatus("PENDING");
        repo.save(order);
        kafkaTemplate.send("order-events", new OrderCreatedEvent(id, order.getAmount()));
        return "Order created with id " + id;
    }

    public Order getOrder(String id) {
        return repo.findById(id);
    }
}
