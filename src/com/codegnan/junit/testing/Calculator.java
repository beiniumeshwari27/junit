package com.codegnan.junit.testing;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            // unreachable code error if anything is written after throw in this block [web:6][web:14]
            throw new ArithmeticException("Cannot divide by Zero");
        }
        return a / b;
    }

    public int[] getEvenNumbers() {
        return new int[] { 2, 4, 6, 8 };
    }
}