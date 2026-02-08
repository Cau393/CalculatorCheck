package com.caue;

public class Calculator {
    public int add(int a, int b) { return a + b; }

    public int subtract(int a, int b) { return a - b; }

    public int multiply(int a, int b) { return a * b; }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    public int power(int base, int exponent) {return (int) Math.pow(base, exponent);}

    public double squareRoot(double a) {
        if (a < 0) {
            throw new IllegalArgumentException("Cannot calculate square root of negative number");
        }
        return Math.sqrt(a);
    }

    public int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial not defined for negative numbers");
        }

        int total = 1;

        while (n > 1) {
            total *= n;
            n--;
        }

        return total;
    }

    public boolean isEven(int number) { return number % 2 == 0; }

    public int absolute(int number) { return Math.abs(number); }

    public int max(int a, int b) { return Math.max(a, b); }

}