package com.example.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StringCalculatorTest {

    @Mock
    private Calculator calculator;

    @InjectMocks
    private StringCalculator stringCalculator;

    @BeforeEach
    void setUp() {
        stringCalculator = new StringCalculator(calculator);
    }

    @Test
    @DisplayName("Should add two numbers when valid strings are provided")
    void shouldAddTwoNumbersWhenValidStringsAreProvided() {
        // Arrange
        when(calculator.add(1.0, 2.0)).thenReturn(3.0);

        // Act
        String result = stringCalculator.add("1", "2");

        // Assert
        assertEquals("3", result);
        verify(calculator).add(1.0, 2.0);
    }

    @Test
    @DisplayName("Should subtract two numbers when valid strings are provided")
    void shouldSubtractTwoNumbersWhenValidStringsAreProvided() {
        // Arrange
        when(calculator.subtract(2.0, 1.0)).thenReturn(1.0);

        // Act
        String result = stringCalculator.subtract("2", "1");

        // Assert
        assertEquals("1", result);
        verify(calculator).subtract(2.0, 1.0);
    }

    @Test
    @DisplayName("Should multiply two numbers when valid strings are provided")
    void shouldMultiplyTwoNumbersWhenValidStringsAreProvided() {
        // Arrange
        when(calculator.multiply(2.0, 3.0)).thenReturn(6.0);

        // Act
        String result = stringCalculator.multiply("2", "3");

        // Assert
        assertEquals("6", result);
        verify(calculator).multiply(2.0, 3.0);
    }

    @Test
    @DisplayName("Should divide two numbers when valid strings are provided")
    void shouldDivideTwoNumbersWhenValidStringsAreProvided() {
        // Arrange
        when(calculator.divide(6.0, 2.0)).thenReturn(3.0);

        // Act
        String result = stringCalculator.divide("6", "2");

        // Assert
        assertEquals("3", result);
        verify(calculator).divide(6.0, 2.0);
    }

    @Test
    @DisplayName("Should throw ArithmeticException when division by zero")
    void shouldThrowArithmeticExceptionWhenDivisionByZero() {
        // Arrange
        when(calculator.divide(anyDouble(), eq(0.0))).thenThrow(new ArithmeticException());

        // Act & Assert
        assertThrows(ArithmeticException.class, () -> stringCalculator.divide("6", "0"));
        verify(calculator).divide(6.0, 0.0);
    }

    @Test
    @DisplayName("Should evaluate expression when valid expression is provided")
    void shouldEvaluateExpressionWhenValidExpressionIsProvided() {
        // Arrange
        when(calculator.add(1.0, 2.0)).thenReturn(3.0);

        // Act
        String result = stringCalculator.evaluate("1 + 2");

        // Assert
        assertEquals("3", result);
        verify(calculator).add(1.0, 2.0);
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when invalid expression is provided")
    void shouldThrowIllegalArgumentExceptionWhenInvalidExpressionIsProvided() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> stringCalculator.evaluate("1 2"));
    }

    @Test
    @DisplayName("Should sum multiple numbers when valid string is provided")
    void shouldSumMultipleNumbersWhenValidStringIsProvided() {
        // Arrange
        when(calculator.add(anyDouble(), anyDouble())).thenAnswer(invocation -> {
            Object[] args = invocation.getArguments();
            return (double) args[0] + (double) args[1];
        });

        // Act
        String result = stringCalculator.sumMultiple("1,2,3,4");

        // Assert
        assertEquals("10", result);
        verify(calculator, times(3)).add(anyDouble(), anyDouble());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when null string is provided")
    void shouldThrowIllegalArgumentExceptionWhenNullStringIsProvided() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> stringCalculator.sumMultiple(null));
    }

    @Test
    @DisplayName("Should return true when valid number string is provided")
    void shouldReturnTrueWhenValidNumberStringIsProvided() {
        // Act
        boolean result = stringCalculator.isValidNumber("123");

        // Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return false when invalid number string is provided")
    void shouldReturnFalseWhenInvalidNumberStringIsProvided() {
        // Act
        boolean result = stringCalculator.isValidNumber("abc");

        // Assert
        assertFalse(result);
    }
}