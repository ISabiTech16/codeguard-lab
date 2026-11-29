package com.lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class FlakyTest {

    @Test
    void sometimesFails() {
        assertTrue(Math.random() < 0.5);
    }
}
// Retrigger sandbox validation
// Triggering sandbox validation one more time
