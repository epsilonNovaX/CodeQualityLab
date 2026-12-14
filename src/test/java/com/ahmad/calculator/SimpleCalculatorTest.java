package com.ahmad.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleCalculatorTest {

    SimpleCalculator calculator = new SimpleCalculator();

    @Test
    void shouldAddTwoNumbers() {
        assertEquals(4, calculator.add(2, 2));
    }

    @Test
    void shouldSubtractTwoNumbers() {
        assertEquals(3, calculator.subtract(5, 2));
    }

    @Test
    void shouldMultiplyTwoNumbers() {
        assertEquals(12, calculator.multiply(3, 4));
    }

    @Test
    void shouldDivideTwoNumbers() {
        assertEquals(5.0, calculator.divide(10, 2));
    }

    @Test
    void shouldThrowExceptionWhenDividingByZero() {

        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.divide(10, 0)
        );
    }
}