package com.example.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExpressoesTest {

    @Test
    void testSoma() {
        String[] tokens = {"2", "3", "+"}; assertEquals(5.0, Service.avaliarRPN(tokens));
    }

    @Test
    void testSomaNegativos() {
        String[] tokens = {"-2", "-3", "+"}; assertEquals(-5.0, Service.avaliarRPN(tokens));
    }

    @Test void testSubtracao() {
        String[] tokens = {"10", "2", "-"}; assertEquals(8.0, Service.avaliarRPN(tokens));
    }

    @Test void testMultiplicacao() {
        String[] tokens = {"4", "3", "*"}; assertEquals(12.0, Service.avaliarRPN(tokens));
    }

    @Test void testDivisao() {
        String[] tokens = {"5", "2", "/"}; assertEquals(2.5, Service.avaliarRPN(tokens));
    }

    @Test void testDivisaoPorZero() {
        String[] tokens = {"5", "0", "/"}; assertThrows(ArithmeticException.class, () -> Service.avaliarRPN(tokens));
    }
}
