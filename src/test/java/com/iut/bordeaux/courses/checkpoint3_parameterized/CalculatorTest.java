package com.iut.bordeaux.courses.checkpoint3_parameterized;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

// The params imports and assertThrows are unused for now: you will need them for the refactoring.
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import com.iut.bordeaux.courses.common.ICalculator;

class CalculatorTest {

    private final ICalculator calc = new CalculatorImpl();

    // TODO:
    // - refactor test cases using Parameterized tests
    // - find and test an "edge case"

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void given2And3_whenSum_thenReturn5() {
        // GIVEN
        int a = 2;
        int b = 3;
        int expectedResult = 5;

        // WHEN
        int result = calc.sum(a, b);

        // THEN
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void given5And3_whenSum_thenReturn8() {
        // GIVEN
        int a = 5;
        int b = 3;
        int expectedResult = 8;

        // WHEN
        int result = calc.sum(a, b);

        // THEN
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void given2And3_whenSubtract_thenReturnMinus1() {
        // GIVEN
        int a = 2;
        int b = 3;
        int expectedResult = -1;

        // WHEN
        int result = calc.subtract(a, b);

        // THEN
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void given7And0_whenSubtract_thenReturn7() {
        // GIVEN
        int a = 7;
        int b = 0;
        int expectedResult = 7;

        // WHEN
        int result = calc.subtract(a, b);

        // THEN
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void given2And3_whenMultiply_thenReturn6() {
        // GIVEN
        int a = 2;
        int b = 3;
        int expectedResult = 6;

        // WHEN
        int result = calc.multiply(a, b);

        // THEN
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void given2And6_whenMultiply_thenReturn12() {
        // GIVEN
        int a = 2;
        int b = 6;
        int expectedResult = 12;

        // WHEN
        int result = calc.multiply(a, b);

        // THEN
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void given12And2_whenDivide_thenReturn6() {
        // GIVEN
        int a = 12;
        int b = 2;
        int expectedResult = 6;

        // WHEN
        int result = calc.divide(a, b);

        // THEN
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void given6And2_whenDivide_thenReturn3() {
        // GIVEN
        int a = 6;
        int b = 2;
        int expectedResult = 3;

        // WHEN
        int result = calc.divide(a, b);

        // THEN
        assertThat(result).isEqualTo(expectedResult);
    }
}