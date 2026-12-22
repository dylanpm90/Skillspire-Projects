package net.skillspire.algorithms;

/**
 * A singly linked list built by hand from Node objects.
 * head is the first node, tail the last node, size the number of nodes.
 * An empty list has head == null, tail == null and size == 0.
 */
public class SinglyLinkedList<T> {

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /** Adds a value at the front. O(1): no loop, only two references change. */
    public void addFirst(T value) {
        // Mon TODO 1 (lesson Part 2): create newNode with new Node<>(value);
        // point newNode.next at head; make head the new node;
        // if tail is null (the list was empty), set tail to the new node too; add 1 to size.
        Node<T> newNode = new Node<>(value);
        newNode.next = head;   // the new node points at the old first node (null if the list was empty)
        head = newNode;        // the new node is now first
        if (tail == null) {    // the list was empty, so the only node is also the last
            tail = newNode;
        }
        size++;
    }

    /** Adds a value at the end. O(1) because the list keeps a tail reference. */
    public void addLast(T value) {
        // Mon TODO 2 (lesson Part 2): create newNode;
        // if head is null, set head and tail to newNode;
        // otherwise set tail.next to newNode, then move tail to newNode; add 1 to size.
        Node<T> newNode = new Node<>(value);
        if (head == null) {    // empty list: the new node is first and last
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode; // the old last node points at the new node
            tail = newNode;      // the new node is now last
        }
        size++;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** Visits n nodes in O(n) steps. Repeated string copying takes O(n^2) time for fixed-width values. */
    @Override
    public String toString() {
        String text = "";
        Node<T> current = head;
        while (current != null) {
            text += current.data + " -> ";
            current = current.next;
        }
        return text + "null";
    }

    /** The same values in reverse order, built with recursion instead of a loop. */
    public String toStringBackward() {
        // Mon TODO 6 (lesson Part 7): return backwardFrom(head) + "null";
        // then write the private recursive helper below this method:
        //   private String backwardFrom(Node<T> node)
        //   base case: node is null, return ""
        //   recursive case: return backwardFrom(node.next) + node.data + " -> ";
        return backwardFrom(head) + "null";
    }

    // Base case: node is null (past the last node), so there is nothing to add.
// Recursive case: build the text for the rest of the list first, then add this node's value.
    private String backwardFrom(Node<T> node) {
        if (node == null) { // base case
            return "";
        }
        return backwardFrom(node.next) + node.data + " -> ";
    }
}
