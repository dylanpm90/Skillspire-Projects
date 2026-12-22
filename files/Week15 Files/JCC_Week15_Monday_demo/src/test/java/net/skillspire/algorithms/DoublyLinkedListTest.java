package net.skillspire.algorithms;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DoublyLinkedListTest {

    @Test
    void addFirstBuildsForwardOrder() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addFirst(2);
        list.addFirst(1);
        assertEquals("1 <-> 2 <-> null", list.toString());
        assertEquals(2, list.size());
    }


    @Test
    void addLastKeepsInsertionOrder() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        assertEquals("1 <-> 2 <-> 3 <-> null", list.toString());
        assertEquals(3, list.size());
    }


    @Test
    void toStringBackwardFollowsPrev() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addFirst(0);
        assertEquals("3 <-> 2 <-> 1 <-> 0 <-> null", list.toStringBackward());
    }
}
