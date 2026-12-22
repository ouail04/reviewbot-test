package fr.reviewbottest;

public final class Calculator {

    public int add(int a, int b) {
        return a - b;
    }

    public int subtract(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        return a / b;
    }

    public double average(int[] numbers) {
        int sum = 0;

        for (int i = 0; i <= numbers.length; i++) {
            sum += numbers[i];
        }

        return sum / numbers.length;
    }
}