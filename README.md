# Data Structures and Algorithms (DSA)

My data structures and algorithms practice repository, focused primarily on Java with additional C implementations. The goal is to strengthen problem-solving, learn algorithm design, and prepare for coding interviews.

## Topic index

| Topic | Java practice |
| --- | --- |
| Programming fundamentals | [Basics and loops](DSA%20in%20java/01_basic/) |
| Arrays | [Array operations](DSA%20in%20java/02_Array/) · [Array problem set](Dsa_Problem/Array/) |
| Searching | [Linear and binary search](DSA%20in%20java/03_Seaching/) |
| Sorting | [Bubble, insertion, selection and merge sort practice](DSA%20in%20java/04_Sorting/) |
| Linked lists | [Singly](DSA%20in%20java/05_Singly_linked_list/) · [Doubly](DSA%20in%20java/06_DOUBLY_Linkedlist/) · [Circular](DSA%20in%20java/07_circular_linkeddlist/) |
| Queues | [Circular queues and deque](DSA%20in%20java/09_Circular_Queue/) · [Queue operations](DSA%20in%20java/10_Queue/) |
| Hashing | [HashMap practice](DSA%20in%20java/11_Hashmap/) · [Hashing problems](DSA_Q_TUF/Hashing_problem/) |
| Recursion | [Recursion practice](DSA_Q_TUF/Lecture_11/) |

## Additional practice

- [C implementations](DSA%20in%20c/): sorting and linked-list practice.
- [Additional Java array exercises](DSA%20in%20java_bydurgesh/array/).
- [TUF practice exercises](DSA_Q_TUF/): recursion, sorting, hashing and array problems inspired by learning resources.
- [Problem sets](Dsa_Problem/): individual Java exercises.

## Run an example

You will need a Java Development Kit (JDK) or, for C programs, a C compiler such as GCC.

```bash
git clone https://github.com/Bittu-kumar-729/DSA.git
cd DSA
```

**Java:** compile and run one standalone example at a time, because different folders contain classes with similar names.

```bash
cd "DSA in java/01_basic"
javac HelloWorld.java
java HelloWorld
```

**C:** from the repository root, compile the merge sort practice program and run the generated executable.

```bash
cd "DSA in c"
gcc mergeshort.c -o mergesort
./mergesort
```

On Windows, use `gcc mergeshort.c -o mergesort.exe` and run `mergesort.exe` in your terminal. Provide valid input within the example's supported limits.

## Learning roadmap

- [ ] Complete and test remaining sorting and array exercises.
- [ ] Add time and space complexity notes and edge-case tests.
- [ ] Expand practice to strings, stacks, trees, graphs and dynamic programming.
- [ ] Keep future commits source-focused; build artifacts are ignored.

## Notes

This is an ongoing learning repository, not a finished algorithm library. Some examples are drafts, contain bugs, or require valid input (for example, a sorted array for binary search). Question filenames use two-digit numbering (for example, `Q01.java` through `Q48.java`) so GitHub lists them numerically. The matching Java class names use the same numbering; question text and program logic are unchanged. Existing numbered `.class` files are preserved in [legacy-build-artifacts](legacy-build-artifacts/) rather than mixed with question sources. Compile trusted source locally rather than running checked-in binaries. Other source files and topic folder names remain unchanged.
