package com.example.calculator;

/**
 * A calculator that performs operations on string representations of numbers.
 * This class handles parsing and validation of string inputs.
 */
public class StringCalculator {

    private final Calculator calculator;

    /**
     * Constructs a new StringCalculator with a default Calculator instance.
     */
    public StringCalculator() {
        this.calculator = new Calculator();
    }

    /**
     * Constructs a new StringCalculator with a custom Calculator instance.
     *
     * @param calculator the calculator to use
     */
    public StringCalculator(Calculator calculator) {
        this.calculator = calculator;
    }

    /**
     * Adds two numbers provided as strings.
     *
     * @param a the first number as a string
     * @param b the second number as a string
     * @return the sum as a string
     * @throws NumberFormatException if either input is not a valid number
     */
    public String add(String a, String b) {
        validateInput(a);
        validateInput(b);
        
        double numA = parseNumber(a);
        double numB = parseNumber(b);
        double result = calculator.add(numA, numB);
        
        return formatResult(result);
    }

    /**
     * Subtracts two numbers provided as strings.
     *
     * @param a the first number as a string
     * @param b the second number as a string
     * @return the difference as a string
     * @throws NumberFormatException if either input is not a valid number
     */
    public String subtract(String a, String b) {
        validateInput(a);
        validateInput(b);
        
        double numA = parseNumber(a);
        double numB = parseNumber(b);
        double result = calculator.subtract(numA, numB);
        
        return formatResult(result);
    }

    /**
     * Multiplies two numbers provided as strings.
     *
     * @param a the first number as a string
     * @param b the second number as a string
     * @return the product as a string
     * @throws NumberFormatException if either input is not a valid number
     */
    public String multiply(String a, String b) {
        validateInput(a);
        validateInput(b);
        
        double numA = parseNumber(a);
        double numB = parseNumber(b);
        double result = calculator.multiply(numA, numB);
        
        return formatResult(result);
    }

    /**
     * Divides two numbers provided as strings.
     *
     * @param a the dividend as a string
     * @param b the divisor as a string
     * @return the quotient as a string
     * @throws NumberFormatException if either input is not a valid number
     * @throws ArithmeticException if b is zero
     */
    public String divide(String a, String b) {
        validateInput(a);
        validateInput(b);
        
        double numA = parseNumber(a);
        double numB = parseNumber(b);
        double result = calculator.divide(numA, numB);
        
        return formatResult(result);
    }

    /**
     * Evaluates a simple mathematical expression in string format.
     * Supports basic operations: +, -, *, /
     *
     * @param expression the expression to evaluate (e.g., "5 + 3")
     * @return the result as a string
     * @throws IllegalArgumentException if expression format is invalid
     */
    public String evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }
        
        expression = expression.trim();
        
        // Find the operator
        String operator = null;
        int operatorIndex = -1;
        
        for (int i = 1; i < expression.length(); i++) { // Start at 1 to handle negative numbers
            char c = expression.charAt(i);
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                operator = String.valueOf(c);
                operatorIndex = i;
                break;
            }
        }
        
        if (operator == null) {
            throw new IllegalArgumentException("No valid operator found in expression: " + expression);
        }
        
        String leftOperand = expression.substring(0, operatorIndex).trim();
        String rightOperand = expression.substring(operatorIndex + 1).trim();
        
        switch (operator) {
            case "+":
                return add(leftOperand, rightOperand);
            case "-":
                return subtract(leftOperand, rightOperand);
            case "*":
                return multiply(leftOperand, rightOperand);
            case "/":
                return divide(leftOperand, rightOperand);
            default:
                throw new IllegalArgumentException("Invalid operator: " + operator);
        }
    }

    /**
     * Adds multiple numbers provided as a comma-separated string.
     *
     * @param numbers comma-separated numbers (e.g., "1,2,3,4")
     * @return the sum as a string
     * @throws IllegalArgumentException if input is invalid
     */
    public String sumMultiple(String numbers) {
        if (numbers == null || numbers.trim().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be null or empty");
        }
        
        String[] parts = numbers.split(",");
        double sum = 0;
        
        for (String part : parts) {
            validateInput(part.trim());
            sum = calculator.add(sum, parseNumber(part.trim()));
        }
        
        return formatResult(sum);
    }

    /**
     * Validates that the input string is not null or empty.
     *
     * @param input the input to validate
     * @throws IllegalArgumentException if input is null or empty
     */
    private void validateInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be null or empty");
        }
    }

    /**
     * Parses a string to a double.
     *
     * @param number the string to parse
     * @return the parsed double value
     * @throws NumberFormatException if the string is not a valid number
     */
    private double parseNumber(String number) {
        try {
            return Double.parseDouble(number.trim());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Invalid number format: " + number);
        }
    }

    /**
     * Formats a double result to a string.
     * Removes unnecessary decimal places.
     *
     * @param result the result to format
     * @return the formatted string
     */
    private String formatResult(double result) {
        // If the result is a whole number, don't show decimal places
        if (result == (long) result) {
            return String.valueOf((long) result);
        }
        return String.valueOf(result);
    }

    /**
     * Checks if a string represents a valid number.
     *
     * @param str the string to check
     * @return true if the string is a valid number, false otherwise
     */
    public boolean isValidNumber(String str) {
        if (str == null || str.trim().isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(str.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
