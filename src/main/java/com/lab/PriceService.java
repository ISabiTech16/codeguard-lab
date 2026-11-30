package com.lab;

public class PriceService {
    /** Returns null for a non-positive quantity. */
    public Double total(double unitPrice, int quantity) {
        if (quantity <= 0) {
            return null;
        }
        double gross = unitPrice * quantity;
        return quantity > 10 ? gross * 0.9 : gross;
    }
}
