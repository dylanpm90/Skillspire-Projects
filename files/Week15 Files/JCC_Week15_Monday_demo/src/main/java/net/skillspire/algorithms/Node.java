package net.skillspire.algorithms;

/**
 * One box in a singly linked list: a value and a reference to the next box.
 * T is a type parameter: Node<String> holds a String, Node<Integer> holds an Integer.
 * The fields are package-private (no modifier), so SinglyLinkedList in the same package can
 * use them directly, and code outside the package cannot.
 */
class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null; // a new node is not linked to anything yet
    }
}
