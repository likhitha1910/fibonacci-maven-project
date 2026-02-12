package com.assignment.fibonacci;

import org.junit.Test;
import static org.junit.Assert.*;

public class FibonacciTest {

    Fibonacci fibonacci = new Fibonacci();

    @Test
    public void testFibZero() {
        assertEquals(0, fibonacci.fib(0));
    }

    @Test
    public void testFibOne() {
        assertEquals(1, fibonacci.fib(1));
    }

    @Test
    public void testFibFive() {
        assertEquals(5, fibonacci.fib(5));
    }

    @Test
    public void testFibSeven() {
        assertEquals(13, fibonacci.fib(7));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeInput() {
        fibonacci.fib(-1);
    }
}