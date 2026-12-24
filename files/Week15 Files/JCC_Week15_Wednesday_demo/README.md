# JCC Week 15 Wednesday: AI prompt engineering for Java

Student starter. Plain Java 21, Maven and JUnit 5, no Spring. This copies Monday's completed
project and adds an unfinished `SinglyLinkedList.join` plus one smoke test.
Monday's files are the given starting checkpoint, not new Wednesday tasks.

## Open and run

Open this folder (the one containing `pom.xml`) in IntelliJ. Set Project SDK and Maven Runner
JRE to JDK 21. Run Maven Lifecycle > `test`: **13 tests, 0 failures, 0 errors, 0 skipped**.
Use the Maven tool window if Maven is not installed on PATH.

**Windows laptop (PowerShell)**

```powershell
java -version
mvn test
```

`ListDemo.main` still runs Monday's unchanged nine-line demonstration. It does not call `join`.
Use `JoinTest` to check Wednesday's work. The stub compiles and passes the initial empty-list
test, but does not meet the rest of the contract.

## Contract and checkpoints

`join(String delimiter)` returns each value's text in order, with delimiters only between
nodes. Empty list: `""`. One value: no delimiter. Empty delimiter: allowed. Null value:
`"null"`. Null delimiter: throw `NullPointerException` even for an empty list.
Preserve all links and the stored size; appending afterward must still work.

| Order | File (under `src/`) | Edit and run checkpoint |
| --- | --- | --- |
| 1 | `main/java/net/skillspire/algorithms/SinglyLinkedList.java` | Wed TODO 1: prompt for and review the `join` body and `Objects` import. Use `StringBuilder`, visit every node, preserve links. Run all tests; trace empty, one and three nodes yourself. |
| 2 | `test/java/net/skillspire/algorithms/JoinTest.java` | Wed TODO 2: request and review five more tests and `assertThrows` import. Cover one value, multiple/empty delimiters, null values, null delimiter, and preserved links/size/tail. Run JoinTest, then all tests. Target: 6 JoinTest tests and 18 total. |
| 3 | `main/java/net/skillspire/algorithms/Recursion.java` | Read only: paste both `fibonacciMemo` overloads for an explanation. Check the cache trace for input 4 and run the existing memoized Fibonacci test. |
| 4 | `SinglyLinkedList.java` and `JoinTest.java` | If time: temporarily change the loop to `current != null && current.next != null`, observe failures, ask for a diagnosis, restore the correct condition, then run everything again. Save no deliberate defect. |

**Windows laptop (PowerShell)**

```powershell
mvn -Dtest=JoinTest test
mvn test
```

The lesson **Week 15 Wed: AI Prompt Engineering for Java Coding** has the prompts and workflow.
Use ChatGPT Free in a browser with short pasted snippets. If access is unavailable, the
instructor has example responses for the same exercises. No paid service or upload is needed.
Write down a prompt revision and a result you checked locally. Review AI output before using it.

## Assignment 1

This `join` practice is ungraded and outside the assigned methods, so generated code is
allowed here. For Assignment 1, AI may explain, give hints, interpret errors, review your
attempt and suggest edge cases. Write the required methods and README explanations yourself;
do not request or submit complete AI-written required methods. Briefly disclose AI help in
your README and be able to explain your pointer changes, base cases and recursive steps.
Paste no credentials or personal data into chat.
