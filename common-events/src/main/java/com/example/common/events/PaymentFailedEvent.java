package com.example.common.events;

import java.io.Serializable;

public class PaymentFailedEvent implements Serializable {
    private String orderId;
    private String reason;

    @Override
    public String toString() {
        return "PaymentFailedEvent{" +
                "orderId='" + orderId + '\'' +
                ", reason='" + reason + '\'' +
                '}';
    }

    public PaymentFailedEvent() {}
    public PaymentFailedEvent(String orderId,String reason){
        this.orderId=orderId;
        this.reason=reason;
    }
    public String getOrderId(){
        return orderId;
    }
    public String getReason(){
        return reason;
    }
}