package net.skillspire.algorithms;

import java.util.HashMap;
import java.util.Map;

/**
 * Recursive methods from the lesson. Each one names its base case and its recursive case.
 */
public final class Recursion {

    // Counts calls to fibonacci and fibonacciMemo so the demo can compare them.
    private static long calls = 0;

    private Recursion() {
    }

    public static long getCalls() {
        return calls;
    }

    public static void resetCalls() {
        calls = 0;
    }

    // Base case: 0! is 1.
    // Recursive case: n! is n * (n - 1)!
    public static long factorial(int n) {
        // Mon TODO 5 (lesson Part 5): if n < 0, throw new IllegalArgumentException("n must be 0 or more, was " + n);
        // base case: if n == 0, return 1;
        // recursive case: return n * factorial(n - 1);
        if (n < 0) {
            throw new IllegalArgumentException("n must be 0 or more, was " + n);
        }
        if (n == 0) {
            return 1;                    // base case
        }
        return n * factorial(n - 1);     // recursive case
    }

    // Base case: the sum of 1..0 is 0.
    // Recursive case: the sum of 1..n is n plus the sum of 1..(n - 1).
    public static int sum(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + sum(n - 1);
    }

    // Base case: anything to the power 0 is 1.
    // Recursive case: base^exp is base * base^(exp - 1).
    public static long power(long base, int exp) {
        if (exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }

    // Base case: fibonacci(0) is 0 and fibonacci(1) is 1.
    // Recursive case: fibonacci(n) is fibonacci(n - 1) + fibonacci(n - 2).
    // O(2^n) time: the same values are computed again and again.
    public static long fibonacci(int n) {
        calls++;
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Same answer, but each value is computed once and remembered in a map. O(n) time.
    public static long fibonacciMemo(int n) {
        return fibonacciMemo(n, new HashMap<>());
    }

    // Base case: n is 0 or 1, or the answer for n is already in memo.
    // Recursive case: compute fibonacciMemo(n - 1) + fibonacciMemo(n - 2) once, store it, return it.
    private static long fibonacciMemo(int n, Map<Integer, Long> memo) {
        // Mon TODO 7 (lesson Part 8): replace the return below with
        // 1. base case: if n <= 1, return n;
        // 2. if memo.containsKey(n), return memo.get(n);
        // 3. long result = fibonacciMemo(n - 1, memo) + fibonacciMemo(n - 2, memo);
        // 4. memo.put(n, result); then return result;
        calls++;
        if (n <= 1) {
            return n;                         // base case
        }
        if (memo.containsKey(n)) {
            return memo.get(n);               // already computed: no more calls
        }
        long result = fibonacciMemo(n - 1, memo) + fibonacciMemo(n - 2, memo);
        memo.put(n, result);                  // remember it
        return result;
    }

    // Returns the index of target in a sorted array, or -1 if it is not there. O(log n) time.
    public static int binarySearch(int[] sorted, int target) {
        return binarySearch(sorted, target, 0, sorted.length - 1);
    }

    // Base case: left > right means the range is empty, so target is not there.
    // Recursive case: look at the middle, then search only the half that can contain target.
    private static int binarySearch(int[] sorted, int target, int left, int right) {
        // Mon TODO 8 (if ahead, lesson Part 9): base case: if left > right, return -1;
        // int mid = left + (right - left) / 2; if sorted[mid] == target, return mid;
        // if sorted[mid] > target, return binarySearch(sorted, target, left, mid - 1);
        // otherwise return binarySearch(sorted, target, mid + 1, right);
        return -1;
    }
}
