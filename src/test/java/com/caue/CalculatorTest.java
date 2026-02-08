package com.caue;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Calculator Tests")
public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // --- Add Tests ---
    @Nested
    public class addTests {
        @Test
        @DisplayName("Add two positive numbers")
        void testAddPositive() {
            assertEquals(8, calculator.add(5, 3));
        }

        @Test
        @DisplayName("Add negative numbers")
        void testAddNegative() {
            assertEquals(-8, calculator.add(-5, -3));
        }

        @Test
        @DisplayName("Add with zero")
        void testAddZero() {
            assertEquals(5, calculator.add(5, 0));
        }
    }

    // --- Subtract Tests ---
    @Nested
    public class subtractTests {
        @Test
        @DisplayName("Subtract two positive numbers")
        void testSubtractPositive() {
            assertEquals(2, calculator.subtract(5, 3));
        }

        @Test
        @DisplayName("Subtract giving negative result")
        void testSubtractNegativeResult() {
            assertEquals(-2, calculator.subtract(3, 5));
        }

        @Test
        @DisplayName("Subtract with zero")
        void testSubtractZero() {
            assertEquals(5, calculator.subtract(5, 0));
        }
    }

    // --- Multiply Tests ---
    @Nested
    public class multiplyTests {
        @Test
        @DisplayName("Multiply two positive numbers")
        void testMultiplyPositive() {
            assertEquals(15, calculator.multiply(3, 5));
        }

        @Test
        @DisplayName("Multiply by zero")
        void testMultiplyZero() {
            assertEquals(0, calculator.multiply(5, 0));
        }

        @Test
        @DisplayName("Multiply negative numbers")
        void testMultiplyNegative() {
            assertEquals(15, calculator.multiply(-3, -5));
        }
    }

    // --- Divide Tests ---
    @Nested
    public class divideTests {
        @Test
        @DisplayName("Divide two numbers perfectly")
        void testDivideClean() {
            assertEquals(2.0, calculator.divide(10.0, 5.0));
        }

        @Test
        @DisplayName("Divide resulting in decimal")
        void testDivideDecimal() {
            // Using delta of 0.001 for double comparison
            assertEquals(2.5, calculator.divide(5.0, 2.0), 0.001);
        }

        @Test
        @DisplayName("Divide by negative number")
        void testDivideNegative() {
            assertEquals(-2.0, calculator.divide(10.0, -5.0));
        }

        @Test
        @DisplayName("Divide by zero throws exception")
        void testDivideByZero() {
            Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
                calculator.divide(10.0, 0.0);
            });
            assertEquals("Cannot divide by zero", exception.getMessage());
        }

        @ParameterizedTest
        @MethodSource("provideDivisionTestCases")
        void testDivision(double a, double b, double expected) {
            assertEquals(expected, calculator.divide(a, b), 0.001);
        }

        static Stream provideDivisionTestCases() {
            return Stream.of( Arguments.of(10.0, 2.0, 5.0),
                    Arguments.of(15.0, 3.0, 5.0),
                    Arguments.of(20.0, 4.0, 5.0),
                    Arguments.of(100.0, 10.0, 10.0),
                    Arguments.of(7.0, 2.0, 3.5) );
        }
    }

    // --- Power Tests ---
    @Nested
    public class powerTests {
        @Test
        @DisplayName("Power of positive exponent")
        void testPowerPositive() {
            assertEquals(8, calculator.power(2, 3));
        }

        @Test
        @DisplayName("Power of zero exponent")
        void testPowerZeroExponent() {
            assertEquals(1, calculator.power(5, 0));
        }

        @Test
        @DisplayName("Power with negative base")
        void testPowerNegativeBase() {
            assertEquals(9, calculator.power(-3, 2));
        }
    }

    // --- Square Root Tests ---
    @Nested
    public class squareRootTests {
        @Test
        @DisplayName("Square root of perfect square")
        void testSquareRootPerfect() {
            assertEquals(5.0, calculator.squareRoot(25.0));
        }

        @Test
        @DisplayName("Square root of non-perfect square")
        void testSquareRootDecimal() {
            assertEquals(1.414, calculator.squareRoot(2.0), 0.001);
        }

        @Test
        @DisplayName("Square root of negative throws exception")
        void testSquareRootNegative() {
            Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
                calculator.squareRoot(-5.0);
            });
            assertEquals("Cannot calculate square root of negative number", exception.getMessage());
        }
    }

    // --- Factorial Tests ---
    @Nested
    public class factorialTests {
        @Test
        @DisplayName("Factorial of positive number")
        void testFactorialPositive() {
            assertEquals(120, calculator.factorial(5));
        }

        @Test
        @DisplayName("Factorial of zero")
        void testFactorialZero() {
            assertEquals(1, calculator.factorial(0));
        }

        @Test
        @DisplayName("Factorial of negative throws exception")
        void testFactorialNegative() {
            Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
                calculator.factorial(-1);
            });
            assertEquals("Factorial not defined for negative numbers", exception.getMessage());
        }
    }

    // --- IsEven Tests ---
    @Nested
    public class isEvenTests {
        @Test
        @DisplayName("isEven returns true for even number")
        void testIsEvenTrue() {
            Assertions.assertTrue(calculator.isEven(4));
        }

        @Test
        @DisplayName("isEven returns false for odd number")
        void testIsEvenFalse() {
            Assertions.assertFalse(calculator.isEven(5));
        }
    }

    // --- Absolute Tests ---
    @Nested
    public class absoluteTests {
        @Test
        @DisplayName("Absolute of positive number")
        void testAbsolutePositive() {
            assertEquals(10, calculator.absolute(10));
        }

        @Test
        @DisplayName("Absolute of negative number")
        void testAbsoluteNegative() {
            assertEquals(10, calculator.absolute(-10));
        }
    }

    // --- Max Tests ---
    @Nested
    public class maxTests {
        @Test
        @DisplayName("Max when first is larger")
        void testMaxFirstLarger() {
            assertEquals(10, calculator.max(10, 5));
        }

        @Test
        @DisplayName("Max when second is larger")
        void testMaxSecondLarger() {
            assertEquals(10, calculator.max(5, 10));
        }

        @Test
        @DisplayName("Max when both are equal")
        void testMaxEqual() {
            assertEquals(5, calculator.max(5, 5));
        }
    }
}