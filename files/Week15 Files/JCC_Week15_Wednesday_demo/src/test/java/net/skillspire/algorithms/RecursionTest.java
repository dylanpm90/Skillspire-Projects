package net.skillspire.algorithms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RecursionTest {

    @Test
    void sumAndPower() {
        assertEquals(15, Recursion.sum(5));
        assertEquals(1024, Recursion.power(2, 10));
    }

    @Test
    void naiveFibonacciRepeatsWork() {
        Recursion.resetCalls();
        assertEquals(55, Recursion.fibonacci(10));
        assertEquals(177, Recursion.getCalls());
    }

    @Test
    void factorial() {
        assertEquals(1, Recursion.factorial(0));
        assertEquals(120, Recursion.factorial(5));
        assertThrows(IllegalArgumentException.class, () -> Recursion.factorial(-1));
    }

    @Test
    void memoizedFibonacciGivesSameAnswerWithFewerCalls() {
        Recursion.resetCalls();
        assertEquals(832040, Recursion.fibonacciMemo(30));
        assertTrue(Recursion.getCalls() < 100, "calls were " + Recursion.getCalls());
    }

    @Test
    void binarySearchFindsIndexOrMinusOne() {
        int[] sorted = {2, 5, 8, 12, 16, 23, 38};
        assertEquals(5, Recursion.binarySearch(sorted, 23));
        assertEquals(0, Recursion.binarySearch(sorted, 2));
        assertEquals(-1, Recursion.binarySearch(sorted, 7));
    }
}
