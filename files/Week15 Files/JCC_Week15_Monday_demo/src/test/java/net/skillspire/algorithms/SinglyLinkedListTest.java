package net.skillspire.algorithms;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SinglyLinkedListTest {

    @Test
    void emptyListPrintsNull() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertTrue(list.isEmpty());
        assertEquals("null", list.toString());
    }

    @Test
    void addFirstPutsValueInFront() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.addFirst(30);
        list.addFirst(20);
        list.addFirst(10);
        assertEquals("10 -> 20 -> 30 -> null", list.toString());
        assertEquals(3, list.size());
    }


    @Test
    void addLastKeepsInsertionOrder() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.addLast(10);
        list.addLast(20);
        list.addFirst(5);
        list.addLast(30);
        assertEquals("5 -> 10 -> 20 -> 30 -> null", list.toString());
        assertEquals(4, list.size());
    }

//    @Disabled("Mon TODO 6: delete this line after writing toStringBackward")
    @Test
    void toStringBackwardReversesOrder() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertEquals("null", list.toStringBackward());
        list.addLast("C-201");
        list.addLast("T-301");
        list.addLast("E-401");
        assertEquals("E-401 -> T-301 -> C-201 -> null", list.toStringBackward());
    }
}
