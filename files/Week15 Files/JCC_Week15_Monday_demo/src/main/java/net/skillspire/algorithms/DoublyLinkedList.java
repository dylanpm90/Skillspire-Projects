package net.skillspire.algorithms;

/**
 * A doubly linked list: each node knows the next node and the previous node,
 * so the list can be walked forward from head and backward from tail.
 */
public class DoublyLinkedList<T> {

    private DoublyNode<T> head;
    private DoublyNode<T> tail;
    private int size;

    /** Adds a value at the front. O(1). */
    public void addFirst(T value) {
        DoublyNode<T> newNode = new DoublyNode<>(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head; // forward link: new node -> old first node
            head.prev = newNode; // backward link: old first node -> new node
            head = newNode;
        }
        size++;
    }

    /** Adds a value at the end. O(1) because the list keeps a tail reference. */
    public void addLast(T value) {
        // Mon TODO 3 (lesson Part 3): mirror addFirst above, at the tail end.
        // Create newNode; if tail is null, set head and tail to newNode;
        // otherwise set tail.next = newNode (forward link), newNode.prev = tail (backward link),
        // then tail = newNode. Add 1 to size.
        DoublyNode<T> newNode = new DoublyNode<>(value);
        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode; // forward link: old last node -> new node
            newNode.prev = tail; // backward link: new node -> old last node
            tail = newNode;
        }
        size++;
    }

    public int size() {
        return size;
    }

    /** Walks forward from head: "1 <-> 2 <-> 3 <-> null". */
    @Override
    public String toString() {
        String text = "";
        DoublyNode<T> current = head;
        while (current != null) {
            text += current.data + " <-> ";
            current = current.next;
        }
        return text + "null";
    }

    /** Walks backward from tail using prev: "3 <-> 2 <-> 1 <-> null". */
    public String toStringBackward() {
        // Mon TODO 4 (lesson Part 3): copy the body of toString above, then change two things:
        // start current at tail instead of head, and move with current.prev instead of current.next.
        String text = "";
        DoublyNode<T> current = tail;
        while (current != null) {
            text += current.data + " <-> ";
            current = current.prev;
        }
        return text + "null";
    }
}
