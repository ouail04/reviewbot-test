package fr.reviewbottest;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void testAddNegativeNumbers() {
        assertEquals(-8, calculator.add(-5, -3));
    }

    @Test
    void testSubtract() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    void testMultiply() {
        assertEquals(15, calculator.multiply(5, 3));
    }

    @Test
    void testDivide() {
        assertEquals(2.5, calculator.divide(5, 2));
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(5, 0));
    }

    @Test
    void testAverage() {
        assertEquals(3.0, calculator.average(
                new int[]{1, 2, 3, 4, 5}
        ));
    }

    @Test
    void testAverageWithDecimalResult() {
        assertEquals(1.5, calculator.average(
                new int[]{1, 2}
        ));
    }

    @Test
    void testAverageWithEmptyArray() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.average(new int[]{}));
    }

    @Test
    void testAverageWithNullArray() {
        assertThrows(NullPointerException.class,
                () -> calculator.average(null));
    }
}
