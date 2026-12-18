package com.iut.bordeaux.courses.checkpoint1_calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.iut.bordeaux.courses.common.ICalculator;

class CalculatorTest {

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void testSum5() {
        // This is an example of a passing test (sum method is already implemented)
        ICalculator calc = new CalculatorImpl();
        int result = calc.sum(2, 3);
        assertThat(result).isEqualTo(5);
    }

    // Each test below fails on purpose: replace fail(...) with a real test, then
    // make it pass by implementing the corresponding method in CalculatorImpl.
    // Work top to bottom: every test is @Disabled, remove the annotation one by one.

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void testSubtract7() {
        // Hint: subtract(28, 11) must return 7
        fail("TODO: write this test, then implement subtract");
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void testMultiply6() {
        // Hint: multiply(2, 3) must return 6
        fail("TODO: write this test, then implement multiply");
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void testMultiply12() {
        // Hint: multiply(2, 6) must return 12
        fail("TODO: write this test, then implement multiply");
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void testDivide6() {
        // Hint: divide(12, 2) must return 6
        fail("TODO: write this test, then implement divide");
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void testDivide3() {
        // Hint: divide(6, 2) must return 3
        fail("TODO: write this test, then implement divide");
    }
}
