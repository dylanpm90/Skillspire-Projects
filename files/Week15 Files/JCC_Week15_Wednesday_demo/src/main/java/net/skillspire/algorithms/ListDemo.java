package net.skillspire.algorithms;

/**
 * Run this class to see every part of today's code at work.
 */
public class ListDemo {

    public static void main(String[] args) {
        // Part 2: a singly linked list of Fleet vehicle IDs waiting for a charger
        SinglyLinkedList<String> queue = new SinglyLinkedList<>();
        queue.addLast("C-201");
        queue.addLast("T-301");
        queue.addLast("E-401");
        queue.addFirst("S-501");
        System.out.println("Singly:   " + queue);
        System.out.println("Size:     " + queue.size());

        // Part 3: a doubly linked list of route stops
        DoublyLinkedList<Integer> stops = new DoublyLinkedList<>();
        stops.addLast(1);
        stops.addLast(2);
        stops.addLast(3);
        stops.addFirst(0);
        System.out.println("Doubly forward:  " + stops);
        System.out.println("Doubly backward: " + stops.toStringBackward());

        // Part 5: the first recursive method
        System.out.println("factorial(5) = " + Recursion.factorial(5));

        // Part 7: recursion on the singly linked list
        System.out.println("Backward: " + queue.toStringBackward());

        // Part 8: the same Fibonacci number, without and with memoization
        Recursion.resetCalls();
        long slow = Recursion.fibonacci(30);
        System.out.println("fibonacci(30) = " + slow + " in " + Recursion.getCalls() + " calls");
        Recursion.resetCalls();
        long fast = Recursion.fibonacciMemo(30);
        System.out.println("fibonacciMemo(30) = " + fast + " in " + Recursion.getCalls() + " calls");

        // Part 9 (if ahead): recursive binary search
        int[] sorted = {2, 5, 8, 12, 16, 23, 38};
        System.out.println("binarySearch(sorted, 23) = " + Recursion.binarySearch(sorted, 23));
    }
}
