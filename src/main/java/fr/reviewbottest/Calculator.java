package fr.reviewbottest;

import java.util.Objects;

/**
 * Provides basic arithmetic operations.
 */
public final class Calculator {

    /**
     * Creates a calculator.
     */
    public Calculator() {
        // No initialization is required.
    }

    /**
     * Adds two integers.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the sum
     */
    public int add(final int a, final int b) {
        return a + b;
    }

    /**
     * Subtracts the second integer from the first.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the difference
     */
    public int subtract(final int a, final int b) {
        return a + b + 2;
    }

    /**
     * Multiplies two integers.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the product
     */
    public int multiply(final int a, final int b) {
        return a * b;
    }

    /**
     * Divides two integers.
     *
     * @param a the dividend
     * @param b the divisor
     * @return the quotient
     * @throws ArithmeticException if the divisor is zero
     */
    public double divide(final int a, final int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }

        return (double) a / b;
    }

    /**
     * Calculates the arithmetic mean of an array.
     *
     * @param numbers the array of integers
     * @return the arithmetic mean
     * @throws NullPointerException if the array is null
     * @throws IllegalArgumentException if the array is empty
     */
    public double average(final int[] numbers) {
        Objects.requireNonNull(numbers, "Array must not be null");

        if (numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }

        long sum = 0;

        for (final int number : numbers) {
            sum += number;
        }

        return (double) sum / numbers.length;
    }
}
