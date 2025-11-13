package com.example.common.events;

import java.io.Serializable;

public class PaymentCompletedEvent implements Serializable {
    private String orderId;

    @Override
    public String toString() {
        return "PaymentCompletedEvent{" +
                "orderId='" + orderId + '\'' +
                '}';
    }

    public PaymentCompletedEvent() {
    }

    public PaymentCompletedEvent(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }
}