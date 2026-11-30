package com.lab; 
import org.junit.jupiter.api.Test; 
import static org.junit.jupiter.api.Assertions.assertTrue; 
class CoinFlipTest { @Test void flips() { assertTrue(java.util.concurrent.ThreadLocalRandom.current().nextBoolean()); } } 
