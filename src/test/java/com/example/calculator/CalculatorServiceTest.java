package com.example.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CalculatorServiceTest {

    @Mock
    private Calculator calculator;

    @InjectMocks
    private CalculatorService calculatorService;

    @BeforeEach
    void setUp() {
        calculatorService = new CalculatorService(calculator);
    }

    @Test
    @DisplayName("Should calculate addition when operation is +")
    void shouldCalculateAdditionWhenOperationIsPlus() {
        when(calculator.add(5.0, 3.0)).thenReturn(8.0);

        double result = calculatorService.calculate(5.0, 3.0, "+");

        assertEquals(8.0, result);
        verify(calculator).add(5.0, 3.0);
    }

    @Test
    @DisplayName("Should calculate subtraction when operation is -")
    void shouldCalculateSubtractionWhenOperationIsMinus() {
        when(calculator.subtract(5.0, 3.0)).thenReturn(2.0);

        double result = calculatorService.calculate(5.0, 3.0, "-");

        assertEquals(2.0, result);
        verify(calculator).subtract(5.0, 3.0);
    }

    @Test
    @DisplayName("Should calculate multiplication when operation is *")
    void shouldCalculateMultiplicationWhenOperationIsMultiply() {
        when(calculator.multiply(5.0, 3.0)).thenReturn(15.0);

        double result = calculatorService.calculate(5.0, 3.0, "*");

        assertEquals(15.0, result);
        verify(calculator).multiply(5.0, 3.0);
    }

    @Test
    @DisplayName("Should calculate division when operation is /")
    void shouldCalculateDivisionWhenOperationIsDivide() {
        when(calculator.divide(6.0, 3.0)).thenReturn(2.0);

        double result = calculatorService.calculate(6.0, 3.0, "/");

        assertEquals(2.0, result);
        verify(calculator).divide(6.0, 3.0);
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when operation is invalid")
    void shouldThrowIllegalArgumentExceptionWhenOperationIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> calculatorService.calculate(5.0, 3.0, "invalid"));
    }

    @Test
    @DisplayName("Should calculate sum of array of numbers")
    void shouldCalculateSumOfArrayOfNumbers() {
        double[] numbers = {1.0, 2.0, 3.0};
        when(calculator.add(anyDouble(), anyDouble())).thenReturn(3.0, 6.0);

        double result = calculatorService.sum(numbers);

        assertEquals(6.0, result);
        verify(calculator, times(2)).add(anyDouble(), anyDouble());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when array is null for sum")
    void shouldThrowIllegalArgumentExceptionWhenArrayIsNullForSum() {
        assertThrows(IllegalArgumentException.class, () -> calculatorService.sum(null));
    }

    @Test
    @DisplayName("Should calculate average of array of numbers")
    void shouldCalculateAverageOfArrayOfNumbers() {
        double[] numbers = {1.0, 2.0, 3.0};
        when(calculator.add(anyDouble(), anyDouble())).thenReturn(3.0, 6.0);
        when(calculator.divide(anyDouble(), anyDouble())).thenReturn(2.0);

        double result = calculatorService.average(numbers);

        assertEquals(2.0, result);
        verify(calculator, times(2)).add(anyDouble(), anyDouble());
        verify(calculator).divide(anyDouble(), anyDouble());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when array is null for average")
    void shouldThrowIllegalArgumentExceptionWhenArrayIsNullForAverage() {
        assertThrows(IllegalArgumentException.class, () -> calculatorService.average(null));
    }

    @Test
    @DisplayName("Should calculate percentage of a value")
    void shouldCalculatePercentageOfAValue() {
        when(calculator.divide(20.0, 100)).thenReturn(0.2);
        when(calculator.multiply(100.0, 0.2)).thenReturn(20.0);

        double result = calculatorService.calculatePercentage(100.0, 20.0);

        assertEquals(20.0, result);
        verify(calculator).divide(20.0, 100);
        verify(calculator).multiply(100.0, 0.2);
    }

    @Test
    @DisplayName("Should calculate distance between two points in 2D space")
    void shouldCalculateDistanceBetweenTwoPointsIn2DSpace() {
        when(calculator.subtract(anyDouble(), anyDouble())).thenReturn(1.0, 2.0);
        when(calculator.power(anyDouble(), anyDouble())).thenReturn(1.0, 4.0, 25.0);
        when(calculator.add(anyDouble(), anyDouble())).thenReturn(5.0);
        when(calculator.squareRoot(5.0)).thenReturn(2.23606797749979);

        double result = calculatorService.calculateDistance(1.0, 2.0, 2.0, 4.0);

        assertEquals(2.23606797749979, result);
        verify(calculator, times(2)).subtract(anyDouble(), anyDouble());
        verify(calculator, times(3)).power(anyDouble(), anyDouble());
        verify(calculator).add(anyDouble(), anyDouble());
        verify(calculator).squareRoot(5.0);
    }

    @Test
    @DisplayName("Should calculate compound interest")
    void shouldCalculateCompoundInterest() {
        when(calculator.divide(anyDouble(), anyDouble())).thenReturn(0.05, 0.004166666666666667, 1.0);
        when(calculator.add(1.0, 0.004166666666666667)).thenReturn(1.0041666666666666);
        when(calculator.multiply(anyDouble(), anyDouble())).thenReturn(12.0, 1.0512710963760241);
        when(calculator.power(1.0041666666666666, 12.0)).thenReturn(1.0512710963760241);
        when(calculator.multiply(1000.0, 1.0512710963760241)).thenReturn(1051.2710963760241);

        double result = calculatorService.calculateCompoundInterest(1000.0, 5.0, 1.0, 12);

        assertEquals(1051.2710963760241, result);
        verify(calculator, times(3)).divide(anyDouble(), anyDouble());
        verify(calculator).add(1.0, 0.004166666666666667);
        verify(calculator, times(2)).multiply(anyDouble(), anyDouble());
        verify(calculator).power(1.0041666666666666, 12.0);
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when principal is negative for compound interest")
    void shouldThrowIllegalArgumentExceptionWhenPrincipalIsNegativeForCompoundInterest() {
        assertThrows(IllegalArgumentException.class, () -> calculatorService.calculateCompoundInterest(-1000.0, 5.0, 1.0, 12));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when rate is negative for compound interest")
    void shouldThrowIllegalArgumentExceptionWhenRateIsNegativeForCompoundInterest() {
        assertThrows(IllegalArgumentException.class, () -> calculatorService.calculateCompoundInterest(1000.0, -5.0, 1.0, 12));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when time is negative for compound interest")
    void shouldThrowIllegalArgumentExceptionWhenTimeIsNegativeForCompoundInterest() {
        assertThrows(IllegalArgumentException.class, () -> calculatorService.calculateCompoundInterest(1000.0, 5.0, -1.0, 12));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when compoundings per year is zero for compound interest")
    void shouldThrowIllegalArgumentExceptionWhenCompoundingsPerYearIsZeroForCompoundInterest() {
        assertThrows(IllegalArgumentException.class, () -> calculatorService.calculateCompoundInterest(1000.0, 5.0, 1.0, 0));
    }

    @Test
    @DisplayName("Should return calculation history")
    void shouldReturnCalculationHistory() {
        calculatorService.calculate(5.0, 3.0, "+");
        calculatorService.calculate(5.0, 3.0, "-");

        List<String> history = calculatorService.getHistory();

        assertEquals(2, history.size());
    }

    @Test
    @DisplayName("Should clear calculation history")
    void shouldClearCalculationHistory() {
        calculatorService.calculate(5.0, 3.0, "+");
        calculatorService.calculate(5.0, 3.0, "-");

        calculatorService.clearHistory();

        assertEquals(0, calculatorService.getHistorySize());
    }
}