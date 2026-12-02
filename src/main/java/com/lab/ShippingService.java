package com.lab;

public class ShippingService {

    /** Orders above 500 ship free; everything else pays a flat 49. */
    public double fee(double orderTotal) {
        if (orderTotal > 500) {
            return 0.0;
        }
        return 49.0;
    }
}
