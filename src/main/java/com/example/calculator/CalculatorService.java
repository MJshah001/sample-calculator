package com.example.calculator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class that provides high-level calculator operations.
 * This class uses the Calculator class and MathUtils to perform complex calculations.
 */
public class CalculatorService {

    private final Calculator calculator;
    private final List<String> calculationHistory;

    /**
     * Constructs a new CalculatorService with a default Calculator instance.
     */
    public CalculatorService() {
        this.calculator = new Calculator();
        this.calculationHistory = new ArrayList<>();
    }

    /**
     * Constructs a new CalculatorService with a custom Calculator instance.
     *
     * @param calculator the calculator to use
     */
    public CalculatorService(Calculator calculator) {
        this.calculator = calculator;
        this.calculationHistory = new ArrayList<>();
    }

    /**
     * Performs a calculation and stores it in history.
     *
     * @param a the first operand
     * @param b the second operand
     * @param operation the operation to perform (+, -, *, /)
     * @return the result of the calculation
     * @throws IllegalArgumentException if operation is invalid
     */
    public double calculate(double a, double b, String operation) {
        double result;
        
        switch (operation) {
            case "+":
                result = calculator.add(a, b);
                break;
            case "-":
                result = calculator.subtract(a, b);
                break;
            case "*":
                result = calculator.multiply(a, b);
                break;
            case "/":
                result = calculator.divide(a, b);
                break;
            case "%":
                result = calculator.modulo(a, b);
                break;
            case "^":
                result = calculator.power(a, b);
                break;
            default:
                throw new IllegalArgumentException("Invalid operation: " + operation);
        }
        
        String historyEntry = String.format("%.2f %s %.2f = %.2f", a, operation, b, result);
        calculationHistory.add(historyEntry);
        
        return result;
    }

    /**
     * Calculates the sum of an array of numbers.
     *
     * @param numbers the array of numbers to sum
     * @return the sum of all numbers
     * @throws IllegalArgumentException if array is null or empty
     */
    public double sum(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        
        double result = 0;
        for (double num : numbers) {
            result = calculator.add(result, num);
        }
        
        calculationHistory.add(String.format("Sum of %d numbers = %.2f", numbers.length, result));
        return result;
    }

    /**
     * Calculates the average of an array of numbers.
     *
     * @param numbers the array of numbers
     * @return the average of all numbers
     * @throws IllegalArgumentException if array is null or empty
     */
    public double average(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        
        double total = sum(numbers);
        double result = calculator.divide(total, numbers.length);
        
        calculationHistory.add(String.format("Average of %d numbers = %.2f", numbers.length, result));
        return result;
    }

    /**
     * Calculates the percentage of a value.
     *
     * @param value the base value
     * @param percentage the percentage to calculate
     * @return the percentage of the value
     */
    public double calculatePercentage(double value, double percentage) {
        double result = calculator.multiply(value, calculator.divide(percentage, 100));
        
        String historyEntry = String.format("%.2f%% of %.2f = %.2f", percentage, value, result);
        calculationHistory.add(historyEntry);
        
        return result;
    }

    /**
     * Calculates the distance between two points in 2D space.
     *
     * @param x1 x coordinate of first point
     * @param y1 y coordinate of first point
     * @param x2 x coordinate of second point
     * @param y2 y coordinate of second point
     * @return the distance between the two points
     */
    public double calculateDistance(double x1, double y1, double x2, double y2) {
        double deltaX = calculator.subtract(x2, x1);
        double deltaY = calculator.subtract(y2, y1);
        
        double deltaXSquared = calculator.power(deltaX, 2);
        double deltaYSquared = calculator.power(deltaY, 2);
        
        double sumOfSquares = calculator.add(deltaXSquared, deltaYSquared);
        double result = calculator.squareRoot(sumOfSquares);
        
        String historyEntry = String.format("Distance from (%.2f, %.2f) to (%.2f, %.2f) = %.2f", 
            x1, y1, x2, y2, result);
        calculationHistory.add(historyEntry);
        
        return result;
    }

    /**
     * Calculates compound interest.
     *
     * @param principal the initial principal
     * @param rate the annual interest rate (as a percentage)
     * @param time the time period in years
     * @param compoundingsPerYear the number of times interest is compounded per year
     * @return the final amount after compound interest
     * @throws IllegalArgumentException if any parameter is negative or compoundings is zero
     */
    public double calculateCompoundInterest(double principal, double rate, double time, int compoundingsPerYear) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Principal, rate, and time must be non-negative");
        }
        if (compoundingsPerYear <= 0) {
            throw new IllegalArgumentException("Compoundings per year must be positive");
        }
        
        double rateDecimal = calculator.divide(rate, 100);
        double ratePerPeriod = calculator.divide(rateDecimal, compoundingsPerYear);
        double onePlusRate = calculator.add(1, ratePerPeriod);
        double exponent = calculator.multiply(compoundingsPerYear, time);
        double multiplier = calculator.power(onePlusRate, exponent);
        double result = calculator.multiply(principal, multiplier);
        
        String historyEntry = String.format("Compound interest: Principal=%.2f, Rate=%.2f%%, Time=%.2f years = %.2f", 
            principal, rate, time, result);
        calculationHistory.add(historyEntry);
        
        return result;
    }

    /**
     * Returns the calculation history.
     *
     * @return a list of all calculations performed
     */
    public List<String> getHistory() {
        return new ArrayList<>(calculationHistory);
    }

    /**
     * Clears the calculation history.
     */
    public void clearHistory() {
        calculationHistory.clear();
    }

    /**
     * Returns the number of calculations in history.
     *
     * @return the size of calculation history
     */
    public int getHistorySize() {
        return calculationHistory.size();
    }
}
