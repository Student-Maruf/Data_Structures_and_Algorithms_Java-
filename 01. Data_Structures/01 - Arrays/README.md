
# Java Array Operations

A collection of fundamental Array Operations implemented in Java as part of my Data Structures and Algorithms (DSA) learning journey.

This section covers five basic array operations with simple code, practical examples and time complexity analysis.

## 📚 Table of Contents

1. [Array Traversal](#1-array-traversal)
2. [Array Insertion](#2-array-insertion)
3. [Array Deletion](#3-array-deletion)
4. [Array Searching](#4-array-searching)
5. [Array Reversing](#5-array-reversing)
6. [Complexity Analysis](#6-complexity-analysis)
7. [How to Run](#7-how-to-run)
8. [Technologies Used](#8-technologies-used)

---

## 1. Array Traversal

**Description:**

Array traversal is the process of accessing and displaying each element of an array one by one.

**Example:**

Input:
```text
10 20 30 40 50
```

Output:
```text
10 20 30 40 50
```

**Algorithm:**
1. Declare an array.
2. Take the array size and elements as input.
3. Use a loop to access each element.
4. Display all elements.

**Time Complexity:** O(n)

**Space Complexity:** O(1) auxiliary space.

**Source File:** `ArrayTraversal.java`

---

## 2. Array Insertion

**Description:**

Array insertion is the process of adding a new element at a specified position in an array.

Existing elements are shifted one position to the right to make space.

**Example:**

Input:
```text
Array: 10 20 30 40 50
Element: 25
Position: 3
```

Output:
```text
10 20 25 30 40 50
```

**Algorithm:**
1. Take the array size and elements.
2. Input the new element.
3. Input the insertion position.
4. Shift elements one position to the right.
5. Insert the new element.
6. Increase the array size.
7. Display the updated array.

**Time Complexity:** O(n) worst case.

**Space Complexity:** O(1) auxiliary space.

**Source File:** `ArrayInsertion.java`

---

## 3. Array Deletion

**Description:**

Array deletion is the process of removing an element from a specified position in an array.

After deletion, the remaining elements are shifted one position to the left.

**Example:**

Input:
```text
Array: 10 20 30 40 50
Position: 3
```

Output:
```text
10 20 40 50
```

**Algorithm:**
1. Take the array size and elements.
2. Input the position to delete.
3. Check whether the position is valid.
4. Shift the following elements one position to the left.
5. Decrease the array size.
6. Display the updated array.

**Time Complexity:** O(n) worst case.

**Space Complexity:** O(1) auxiliary space.

**Source File:** `ArrayDeletion.java`

---

## 4. Array Searching

**Description:**

Array searching is the process of finding a specific element in an array.

This program uses the Linear Search algorithm to check elements one by one.

**Example:**

Input:
```text
Array: 10 20 30 40 50
Search Element: 30
```

Output:
```text
Element found at position: 3
```

**Algorithm:**
1. Take the array size and elements.
2. Input the element to search.
3. Compare the search element with each array element.
4. If a match is found, display its position.
5. Otherwise, display that the element was not found.

**Time Complexity:**
- Best Case: O(1)
- Worst Case: O(n)

**Space Complexity:** O(1)

**Source File:** `ArraySearching.java`

---

## 5. Array Reversing

**Description:**

Array reversing is the process of changing the order of array elements so that the last element becomes the first and the first becomes the last.

The program uses swapping to reverse the array.

**Example:**

Input:
```text
10 20 30 40 50
```

Output:
```text
50 40 30 20 10
```

**Algorithm:**
1. Take the array size and elements.
2. Start from the first element.
3. Swap the first element with the last element.
4. Continue swapping towards the middle.
5. Display the reversed array.

**Time Complexity:** O(n)

**Space Complexity:** O(1) auxiliary space.

**Source File:** `ArrayReversing.java`

---

## 6. Complexity Analysis

| Array Operation | Best Case | Worst Case |
|---|---|---|
| Traversal | O(n) | O(n) |
| Insertion | O(1) | O(n) |
| Deletion | O(1) | O(n) |
| Searching (Linear) | O(1) | O(n) |
| Reversing | O(n) | O(n) |

**Note:** Insertion and deletion at the end take O(1) time when capacity is available. The table describes the standard worst-case behaviour for the operations.

All five implementations use O(1) auxiliary space.

---

## 7. How to Run

**Step 1:** Make sure Java JDK is installed.

**Step 2:** Open the project folder in your terminal.

**Step 3:** Compile the required Java file.

Example:
```bash
javac ArrayTraversal.java
```

**Step 4:** Run the program.

```bash
java ArrayTraversal
```

Repeat the same process for the other Java programs.

---

## 8. Technologies Used

- Programming Language: Java
- IDE: VS Code / IntelliJ IDEA
- Version Control: Git
- Repository Hosting: GitHub

---

## 🎯 Learning Objectives

Through these implementations, I am learning:

- Basic array operations.
- Array indexing and element manipulation.
- Looping and conditional statements.
- Linear searching.
- Swapping array elements.
- Time and space complexity analysis.
- Writing clean and readable Java code.

---

## 👨‍💻 Author

**My DSA Learning Repository**

This repository is part of my continuous journey to improve programming skills, understand data structures and develop problem-solving abilities.

---

⭐ More DSA implementations and problem-solving exercises will be added as I continue learning.
