package com.example.order.listener;

import com.example.common.events.*;
import com.example.order.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderEventListener {
    private final OrderRepository repo;

    public OrderEventListener(OrderRepository r) {
        this.repo = r;
    }

    @KafkaListener(topics = "payment-events", groupId = "order-group")
    public void consume(PaymentCompletedEvent event) {
        System.out.println("event = " + event);
        System.out.println("Payment SUCCESS for " + event.getOrderId());
        repo.updateStatus(event.getOrderId(), "SUCCESS");
    }

    @KafkaListener(topics = "payment-events", groupId = "order-group")
    public void consume(PaymentFailedEvent event) {
        System.out.println("event = " + event);
        System.out.println("Payment FAILED for " + event.getOrderId());
        repo.updateStatus(event.getOrderId(), "FAILED");
    }

//    @KafkaListener(topics = "payment-events", groupId = "order-group")
//    public void consume(Object event) {
//        System.out.println("event = " + event);
//        if (event instanceof PaymentCompletedEvent c) {
//            System.out.println("OrderService: SUCCESS " + c.getOrderId());
//            repo.updateStatus(c.getOrderId(), "SUCCESS");
//        } else if (event instanceof PaymentFailedEvent f) {
//            System.out.println("OrderService: FAILED " + f.getOrderId());
//            repo.updateStatus(f.getOrderId(), "FAILED");
//        }
//    }
}
