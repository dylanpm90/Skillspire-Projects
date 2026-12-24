package net.skillspire.algorithms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
// Wed TODO 2: add static import org.junit.jupiter.api.Assertions.assertThrows.

class JoinTest {

    @Test
    void emptyListJoinsToEmptyText() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertEquals("", list.join(", "));
    }

    // Wed TODO 2: ask for JUnit 5 tests, review the expected values, then add these @Test methods:
    // singleValueHasNoDelimiter: one value, no leading/trailing delimiter.
    // multipleValuesUseDelimiterOnlyBetweenValues: three IDs, multi-character and empty delimiters.
    // nullValueIsPrintedAsText: null followed by C-201 gives "null, C-201".
    // nullDelimiterIsRejectedEvenForEmptyList: assertThrows on empty and nonempty lists.
    // joiningPreservesLinksSizeAndTail: compare toString, size and backward text after joining;
    // append another node afterward and join again to check the tail still works.
}
