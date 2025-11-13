package com.example.common.events;

import java.io.Serializable;

public class OrderCreatedEvent implements Serializable {
    private String orderId;
    private double amount;

    public OrderCreatedEvent() {
    }

    @Override
    public String toString() {
        return "OrderCreatedEvent{" +
                "orderId='" + orderId + '\'' +
                ", amount=" + amount +
                '}';
    }

    public OrderCreatedEvent(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }
}