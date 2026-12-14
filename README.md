# Design and Implementation of Fundamental Data Structures and Algorithms

## 1. Project Overview

This project is a Java console application demonstrating the implementation, operation and analysis of fundamental data structures and algorithms. The application provides an interactive menu for accessing six individual modules.

## 2. Technologies

- Java
- Maven
- IntelliJ IDEA

## 3. Implemented Features

### 3.1 Algorithm Analysis

Algorithm efficiency is evaluated using Big-O notation and execution time measurements. Sorting algorithms are tested on identical randomly generated arrays using `System.nanoTime()`.

### 3.2 Sorting Algorithms

| Algorithm | Working principle | Advantage | Disadvantage |
|---|---|---|---|
| Bubble Sort | Compares and swaps adjacent elements | Simple implementation | Slow for large arrays |
| Insertion Sort | Inserts elements into a sorted portion | Efficient for nearly sorted arrays | Quadratic worst-case complexity |
| Merge Sort | Recursively divides and merges arrays | Efficient for large datasets | Requires additional memory |

All three implemented sorting algorithms are stable.

### 3.3 Trees and Heaps

- **Binary Search Tree:** Supports insertion, searching and in-order traversal. It can be used for ordered data storage and retrieval.
- **Min Heap:** Supports insertion, minimum retrieval and minimum extraction using heapify-up and heapify-down operations. It is commonly used in priority queues and task scheduling.

### 3.4 Recursion

Recursion solves problems by calling the same method with progressively smaller inputs until a base case is reached.

Implemented examples:

- Factorial
- Fibonacci sequence
- Recursive Binary Search

### 3.5 Spam Detection

The spam detector uses naive string matching to identify suspicious keywords within messages. The search is case-insensitive.

The approach is simple but may produce false positives because it does not consider the context of a message.

### 3.6 Basic Data Structures

| Data structure | Supported operations |
|---|---|
| Dynamic Array | Append, indexed access, automatic resizing |
| Singly Linked List | Add first, add last, remove first, traversal |
| Stack | Push, pop (LIFO) |
| Queue | Enqueue, dequeue (FIFO) |

## 4. Complexity Analysis

Big-O notation describes the asymptotic upper bound of an algorithm's time or space requirements as the input size increases.

### Sorting Algorithms

| Algorithm | Best time | Average time | Worst time | Auxiliary space |
|---|---|---|---|---|
| Bubble Sort | O(n²) | O(n²) | O(n²) | O(1) |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |

### Recursive Algorithms and Text Searching

| Algorithm | Worst-case time | Auxiliary space |
|---|---|---|
| Factorial | O(n) | O(n) |
| Fibonacci | O(2ⁿ) | O(n) |
| Binary Search | O(log n) | O(log n) |
| Naive String Matching | O(nm) | O(n + m) |

For string matching, n represents the text length and m represents the pattern length. Auxiliary space includes lowercase string conversion.

### Data Structures

| Operation | Time complexity |
|---|---|
| Dynamic Array access | O(1) |
| Dynamic Array append | Amortized O(1) |
| Linked List insertion at either end | O(1) |
| Linked List traversal | O(n) |
| Stack push/pop | O(1) |
| Queue enqueue/dequeue | O(1) |
| BST insertion/search | O(log n) when balanced, O(n) worst case |
| BST traversal | O(n) |
| Min Heap insertion | Amortized O(log n) |
| Min Heap minimum retrieval | O(1) |
| Min Heap minimum extraction | O(log n) |

All implemented data structures require O(n) storage.

## 5. Experimental Results

The following execution times were obtained using randomly generated arrays.

| Array size | Bubble Sort | Insertion Sort | Merge Sort |
|---:|---:|---:|---:|
| 1,000 | 2.527 ms | 1.462 ms | 0.528 ms |
| 5,000 | 13.200 ms | 3.739 ms | 0.469 ms |
| 10,000 | 30.457 ms | 12.770 ms | 0.582 ms |

Merge Sort demonstrated the best performance across all tested input sizes. For 10,000 elements, it was approximately 52 times faster than Bubble Sort.

Execution times may vary due to JVM optimization, hardware and background processes. The results represent individual measurements rather than a comprehensive benchmark.

## 6. Project Structure

- `Main.java` — console menu and application entry point.
- `AlgorithmAnalysis.java` — sorting performance measurements.
- `SortingAlgorithms.java` — sorting implementations.
- `BinarySearchTree.java` — binary search tree implementation.
- `MinHeap.java` — minimum heap implementation.
- `Recursion.java` — recursive algorithms.
- `SpamDetector.java` — keyword-based spam detection.
- `BasicDataStructures.java` — fundamental data structures.

## 7. How to Run

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Run `Main.java`.
4. Select the desired module from the console menu.


## Application Screenshots

### Console Menu
![Console Menu](img/menu.png)

### Algorithm Analysis
![Benchmark Results](img/benchmark.png)


## 8. Conclusion

The project demonstrates fundamental data structures and algorithms through practical Java implementations. The theoretical and experimental analysis illustrates how algorithm selection affects computational efficiency and highlights the importance of choosing appropriate data structures for different problems.