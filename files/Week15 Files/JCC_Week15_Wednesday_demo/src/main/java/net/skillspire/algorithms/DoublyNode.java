package net.skillspire.algorithms;

/**
 * One box in a doubly linked list: a value, the next box and the previous box.
 */
class DoublyNode<T> {
    T data;
    DoublyNode<T> next;
    DoublyNode<T> prev;

    DoublyNode(T data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
