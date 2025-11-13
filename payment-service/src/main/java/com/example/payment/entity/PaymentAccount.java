package com.example.payment.entity;

public class PaymentAccount {
    private static double BALANCE = 500;

    public static boolean charge(double amt) {
        System.out.println("balance before deducting  = " + BALANCE);
        if (BALANCE >= amt) {
            BALANCE -= amt;
            System.out.println("balance after deducting  = " + BALANCE);
            return true;
        }
        return false;
    }
}