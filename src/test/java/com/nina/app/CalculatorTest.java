package com.nina.app;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;

public class CalculatorTest {

    Calculator calculator;
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }
    @Test
    void shouldMultiplyTwoNumbers() {
        int result = calculator.multiply(2,4);
        assertEquals(10,result);
    }

    @Test
    void shouldMultiplyWithZero() {
        int result = calculator.multiply(0, 5);
        assertEquals(0, result);
    }

    @Test
    void shouldMultiplyNegativeNumbers(){
        int result = calculator.multiply(-3,4);
        assertEquals(-12,result);

    }

    }
