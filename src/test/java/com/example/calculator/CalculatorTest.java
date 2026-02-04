package com.example.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CalculatorTest {

    @InjectMocks
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Should return sum when two numbers are added")
    void shouldReturnSumWhenTwoNumbersAreAdded() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    @DisplayName("Should return difference when second number is subtracted from first")
    void shouldReturnDifferenceWhenSecondNumberIsSubtractedFromFirst() {
        assertEquals(1, calculator.subtract(3, 2));
    }

    @Test
    @DisplayName("Should return product when two numbers are multiplied")
    void shouldReturnProductWhenTwoNumbersAreMultiplied() {
        assertEquals(6, calculator.multiply(2, 3));
    }

    @Test
    @DisplayName("Should return quotient when first number is divided by second")
    void shouldReturnQuotientWhenFirstNumberIsDividedBySecond() {
        assertEquals(2, calculator.divide(6, 3));
    }

    @Test
    @DisplayName("Should throw ArithmeticException when divide by zero")
    void shouldThrowArithmeticExceptionWhenDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(6, 0));
    }

    @Test
    @DisplayName("Should return remainder when first number is divided by second")
    void shouldReturnRemainderWhenFirstNumberIsDividedBySecond() {
        assertEquals(1, calculator.modulo(7, 3));
    }

    @Test
    @DisplayName("Should throw ArithmeticException when modulo by zero")
    void shouldThrowArithmeticExceptionWhenModuloByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.modulo(6, 0));
    }

    @Test
    @DisplayName("Should return power when base is raised to exponent")
    void shouldReturnPowerWhenBaseIsRaisedToExponent() {
        assertEquals(8, calculator.power(2, 3));
    }

    @Test
    @DisplayName("Should return square root when number is positive")
    void shouldReturnSquareRootWhenNumberIsPositive() {
        assertEquals(3, calculator.squareRoot(9));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when square root of negative number")
    void shouldThrowIllegalArgumentExceptionWhenSquareRootOfNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> calculator.squareRoot(-9));
    }

    @Test
    @DisplayName("Should return absolute value when number is positive")
    void shouldReturnAbsoluteValueWhenNumberIsPositive() {
        assertEquals(5, calculator.absolute(5));
    }

    @Test
    @DisplayName("Should return absolute value when number is negative")
    void shouldReturnAbsoluteValueWhenNumberIsNegative() {
        assertEquals(5, calculator.absolute(-5));
    }
}