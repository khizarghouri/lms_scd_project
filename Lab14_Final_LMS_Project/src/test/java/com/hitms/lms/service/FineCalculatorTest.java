package com.hitms.lms.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FineCalculatorTest {
    private final FineCalculator calculator = new FineCalculator();

    @Test
    void noFineWithinGracePeriod() {
        assertEquals(0.0, calculator.calculateFine(5), 0.001);
    }

    @Test
    void fineChargedAfterGracePeriod() {
        assertEquals(2.5, calculator.calculateFine(10), 0.001);
    }

    @Test
    void fineIsCappedAtMaximum() {
        assertEquals(20.0, calculator.calculateFine(60), 0.001);
    }
}
