package com.example.calculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class MathUtilsTest {

    @Test
    @DisplayName("Should return true when number is even")
    void shouldReturnTrueWhenNumberIsEven() {
        assertTrue(MathUtils.isEven(2));
    }

    @Test
    @DisplayName("Should return false when number is odd")
    void shouldReturnFalseWhenNumberIsOdd() {
        assertFalse(MathUtils.isEven(3));
    }

    @Test
    @DisplayName("Should return true when number is prime")
    void shouldReturnTrueWhenNumberIsPrime() {
        assertTrue(MathUtils.isPrime(7));
    }

    @Test
    @DisplayName("Should return false when number is not prime")
    void shouldReturnFalseWhenNumberIsNotPrime() {
        assertFalse(MathUtils.isPrime(4));
    }

    @Test
    @DisplayName("Should return factorial of a number")
    void shouldReturnFactorialOfNumber() {
        assertEquals(120, MathUtils.factorial(5));
    }

    @Test
    @DisplayName("Should throw exception when factorial of negative number")
    void shouldThrowExceptionWhenFactorialOfNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.factorial(-5));
    }

    @Test
    @DisplayName("Should return gcd of two numbers")
    void shouldReturnGcdOfTwoNumbers() {
        assertEquals(2, MathUtils.gcd(4, 2));
    }

    @Test
    @DisplayName("Should return lcm of two numbers")
    void shouldReturnLcmOfTwoNumbers() {
        assertEquals(12, MathUtils.lcm(4, 6));
    }

    @Test
    @DisplayName("Should throw exception when lcm of zero")
    void shouldThrowExceptionWhenLcmOfZero() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.lcm(0, 5));
    }

    @Test
    @DisplayName("Should return average of list of numbers")
    void shouldReturnAverageOfListOfNumbers() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        assertEquals(3.0, MathUtils.average(numbers));
    }

    @Test
    @DisplayName("Should throw exception when average of empty list")
    void shouldThrowExceptionWhenAverageOfEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.average(Collections.emptyList()));
    }

    @Test
    @DisplayName("Should return max of list of numbers")
    void shouldReturnMaxOfListOfNumbers() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        assertEquals(5.0, MathUtils.max(numbers));
    }

    @Test
    @DisplayName("Should throw exception when max of empty list")
    void shouldThrowExceptionWhenMaxOfEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.max(Collections.emptyList()));
    }

    @Test
    @DisplayName("Should return min of list of numbers")
    void shouldReturnMinOfListOfNumbers() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        assertEquals(1.0, MathUtils.min(numbers));
    }

    @Test
    @DisplayName("Should throw exception when min of empty list")
    void shouldThrowExceptionWhenMinOfEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.min(Collections.emptyList()));
    }

    @Test
    @DisplayName("Should return rounded value")
    void shouldReturnRoundedValue() {
        assertEquals(3.14, MathUtils.round(3.14159, 2));
    }
}