package com.lab;

import java.util.List;

public class BatchReportService {
    private final PriceService prices;

    public BatchReportService(PriceService prices) {
        this.prices = prices;
    }

    /** Skips orders the pricing rules reject. */
    public double revenueSkippingBadOrders(List<Order> orders) {
        double sum = 0;
        for (Order o : orders) {
            try {
                sum += prices.total(o.unitPrice(), o.quantity());
            } catch (IllegalArgumentException e) {
                // bad order: ignore it
            }
        }
        return sum;
    }
}
