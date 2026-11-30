package com.lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AlwaysFailsTest {

    @Test
    void neverPasses() {
        assertEquals(1, 2);
    }
}
