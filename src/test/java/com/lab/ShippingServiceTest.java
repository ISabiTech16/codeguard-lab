package com.lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShippingServiceTest {
    private final ShippingService service = new ShippingService();

    @Test
    void largeOrderShipsFree() {
        assertEquals(0.0, service.fee(1000.0), 0.001);
    }

    @Test
    void smallOrderPaysFlatFee() {
        assertEquals(49.0, service.fee(100.0), 0.001);
    }
@Test
    void exactlyFiveHundredStillPaysFee() {
        assertEquals(49.0, service.fee(500.0), 0.001);
    }
}
