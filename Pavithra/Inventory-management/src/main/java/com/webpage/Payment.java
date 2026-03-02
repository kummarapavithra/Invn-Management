package com.webpage;

public class Payment {
    private String status = "PENDING";

    public boolean processPayment(double amount) {
        if (amount > 0) {
            status = "PAID";
            return true;
        } else {
            status = "FAILED";
            return false;
        }
    }

    public boolean refund(double amount) {
        if ("PAID".equals(status) && amount > 0) {
            status = "REFUNDED";
            return true;
        }
        return false;
    }

    public String getStatus() {
        return status;
    }
}
