package com.example.payment.listener;

import com.example.common.events.*;
import com.example.payment.entity.PaymentAccount;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventListener {
    private final KafkaTemplate<String, Object> kt;

    public OrderEventListener(KafkaTemplate<String, Object> kt) {
        this.kt = kt;
    }

    @KafkaListener(topics = "order-events", groupId = "payment-group")
    public void consume(OrderCreatedEvent orderCreatedEvent) {
        System.out.println("PaymentService: processing " + orderCreatedEvent);
        if (PaymentAccount.charge(orderCreatedEvent.getAmount())) {
            System.out.println("Payment success");
            kt.send("payment-events", new PaymentCompletedEvent(orderCreatedEvent.getOrderId()));
        } else {
            System.out.println("Payment failed");
            kt.send("payment-events", new PaymentFailedEvent(orderCreatedEvent.getOrderId(), "Insufficient balance"));
        }
    }
}