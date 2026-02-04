package com.example.calculator;

import java.util.List;

/**
 * Utility class providing advanced mathematical operations.
 * This class contains helper methods for statistical calculations and number validation.
 */
public class MathUtils {

    /**
     * Checks if a number is even.
     *
     * @param number the number to check
     * @return true if the number is even, false otherwise
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    /**
     * Checks if a number is odd.
     *
     * @param number the number to check
     * @return true if the number is odd, false otherwise
     */
    public static boolean isOdd(int number) {
        return number % 2 != 0;
    }

    /**
     * Checks if a number is prime.
     *
     * @param number the number to check
     * @return true if the number is prime, false otherwise
     */
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Calculates the factorial of a number.
     *
     * @param n the number to calculate factorial for
     * @return the factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /**
     * Calculates the greatest common divisor (GCD) of two numbers.
     *
     * @param a the first number
     * @param b the second number
     * @return the GCD of a and b
     */
    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * Calculates the least common multiple (LCM) of two numbers.
     *
     * @param a the first number
     * @param b the second number
     * @return the LCM of a and b
     * @throws IllegalArgumentException if either number is zero
     */
    public static int lcm(int a, int b) {
        if (a == 0 || b == 0) {
            throw new IllegalArgumentException("LCM is not defined for zero");
        }
        return Math.abs(a * b) / gcd(a, b);
    }

    /**
     * Calculates the average of a list of numbers.
     *
     * @param numbers the list of numbers
     * @return the average of the numbers
     * @throws IllegalArgumentException if the list is empty
     */
    public static double average(List<Double> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("Cannot calculate average of empty list");
        }
        double sum = 0;
        for (double num : numbers) {
            sum += num;
        }
        return sum / numbers.size();
    }

    /**
     * Finds the maximum value in a list of numbers.
     *
     * @param numbers the list of numbers
     * @return the maximum value
     * @throws IllegalArgumentException if the list is empty
     */
    public static double max(List<Double> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("Cannot find max of empty list");
        }
        double maximum = numbers.get(0);
        for (double num : numbers) {
            if (num > maximum) {
                maximum = num;
            }
        }
        return maximum;
    }

    /**
     * Finds the minimum value in a list of numbers.
     *
     * @param numbers the list of numbers
     * @return the minimum value
     * @throws IllegalArgumentException if the list is empty
     */
    public static double min(List<Double> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("Cannot find min of empty list");
        }
        double minimum = numbers.get(0);
        for (double num : numbers) {
            if (num < minimum) {
                minimum = num;
            }
        }
        return minimum;
    }

    /**
     * Rounds a number to a specified number of decimal places.
     *
     * @param value the number to round
     * @param decimalPlaces the number of decimal places
     * @return the rounded value
     */
    public static double round(double value, int decimalPlaces) {
        double scale = Math.pow(10, decimalPlaces);
        return Math.round(value * scale) / scale;
    }
}
