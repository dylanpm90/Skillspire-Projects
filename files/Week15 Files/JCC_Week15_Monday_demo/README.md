# JCC Week 15 Monday: linked lists and recursion (student project)

A new plain Java 21 project with Maven and JUnit 5 (no Spring). It builds and runs as given.
Today's work is marked `Mon TODO 1` to `Mon TODO 8`; TODO 8 is if ahead.

The lesson **Week 15 Mon: Linked Lists and Recursion** has the explanations and the full code.
This file is the checklist in the order you use it.

## 1. Open and run it as given

Unzip `JCC_Week15_Monday_demo.zip`. In IntelliJ: File > Open, choose the folder that contains
`pom.xml`. Check File > Project Structure > Project SDK is a JDK 21. Open
`src/main/java/net/skillspire/algorithms/ListDemo.java` and click the green Run arrow next to
`main`. Before any TODO is done you see:

```text
Singly:   null
Size:     0
Doubly forward:  0 <-> null
Doubly backward: TODO 4
factorial(5) = 0
Backward: TODO 6
fibonacci(30) = 832040 in 2692537 calls
fibonacciMemo(30) = 0 in 1 calls
binarySearch(sorted, 23) = -1
```

Run the tests: Maven tool window > Lifecycle > `test`. Expect
`Tests run: 12, Failures: 0, Errors: 0, Skipped: 8` and `BUILD SUCCESS`. The 8 skipped tests
wait for today's TODOs.

## 2. Write the code, in this order

All files are in `src/main/java/net/skillspire/algorithms/`. After each TODO, delete the matching
`@Disabled(...)` line in `src/test/java/net/skillspire/algorithms/` and run the tests again.

| Step | File | TODO | Lesson part | Test to enable |
|---|---|---|---|---|
| 1 | `SinglyLinkedList.java` | `Mon TODO 1`: `addFirst` | Part 2 | `SinglyLinkedListTest.addFirstPutsValueInFront` |
| 2 | `SinglyLinkedList.java` | `Mon TODO 2`: `addLast` | Part 2 | `SinglyLinkedListTest.addLastKeepsInsertionOrder` |
| 3 | `DoublyLinkedList.java` | `Mon TODO 3`: `addLast` with the `prev` link | Part 3 | `DoublyLinkedListTest.addLastKeepsInsertionOrder` |
| 4 | `DoublyLinkedList.java` | `Mon TODO 4`: `toStringBackward` from `tail` | Part 3 | `DoublyLinkedListTest.toStringBackwardFollowsPrev` |
| 5 | `Recursion.java` | `Mon TODO 5`: `factorial` | Part 5 | `RecursionTest.factorial` |
| 6 | `SinglyLinkedList.java` | `Mon TODO 6`: recursive `toStringBackward` and the helper `backwardFrom` | Part 7 | `SinglyLinkedListTest.toStringBackwardReversesOrder` |
| 7 | `Recursion.java` | `Mon TODO 7`: `fibonacciMemo` | Part 8 | `RecursionTest.memoizedFibonacciGivesSameAnswerWithFewerCalls` |
| 8 (if ahead) | `Recursion.java` | `Mon TODO 8`: `binarySearch` | Part 9 | `RecursionTest.binarySearchFindsIndexOrMinusOne` |

`Node.java`, `DoublyNode.java`, both `toString` methods, `DoublyLinkedList.addFirst`, `sum`,
`power` and the naive `fibonacci` are given: read them with the lesson.

## 3. Check

Run `ListDemo` again. With every TODO done:

```text
Singly:   S-501 -> C-201 -> T-301 -> E-401 -> null
Size:     4
Doubly forward:  0 <-> 1 <-> 2 <-> 3 <-> null
Doubly backward: 3 <-> 2 <-> 1 <-> 0 <-> null
factorial(5) = 120
Backward: E-401 -> T-301 -> C-201 -> S-501 -> null
fibonacci(30) = 832040 in 2692537 calls
fibonacciMemo(30) = 832040 in 59 calls
binarySearch(sorted, 23) = 5
```

Without TODO 8, the last line still says `-1`. Run the tests: expect
`Tests run: 12, Failures: 0, Errors: 0, Skipped: 0` once all eight `@Disabled` lines are deleted
(`Skipped: 1` if you left TODO 8).

## 4. After class

The lesson's **Lab practice** and **Assignment 1: Linked Lists and Recursion** (Module 16) build on
this project. The assignment's methods (`removeFirst`, `removeLast`, `get`, `addAt`, `removeAt`,
recursive `reverse`, `size`, `contains`, `findMiddle`, Tower of Hanoi) are not in this project:
write them yourself.
