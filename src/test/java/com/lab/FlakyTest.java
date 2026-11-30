package com.lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class FlakyTest {

   @Test
void sometimesFails() {
    assertTrue(java.util.concurrent.ThreadLocalRandom.current().nextInt(10) >= 3);
}
}
//adding a comment to test
//one more comment for testing
// Retrigger sandbox validation
// Triggering sandbox validation one more time
// retry 2
// Retry test for flaky rerun validation
//retry 3
//retry 4
//retry 5
//retry 6
//retry 7
//adding another comment for test
//retry 8
//retry 9
//retry 10
//retry 11
//retry 12
//retry 13
