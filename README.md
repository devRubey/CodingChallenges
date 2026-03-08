# 💡 CodingChallenges

A collection of algorithm and data structure challenges solved in **JavaScript and Java** — built to sharpen problem-solving skills and prepare for technical interviews.

---

## 📁 Structure

```
CodingChallenges/
├── sorting/                        # JavaScript
│   ├── bubbleSort.js
│   ├── mergeSort.js
│   └── quickSort.js
│
├── recursion/                      # JavaScript
│   └── recursionChallenges.js
│
├── leetcode-style/                 # JavaScript
│   └── leetcodeChallenges.js
│
└── java/                           # Java
    ├── sorting/
    │   ├── BubbleSort.java         # O(n²) — simple swap-based sort
    │   ├── MergeSort.java          # O(n log n) — divide & conquer
    │   └── QuickSort.java          # O(n log n) avg — pivot partitioning
    └── recursion/
        └── RecursionChallenges.java
            # fibonacci()  — memoized
            # factorial()  — classic n!
            # flattenList() — nested list
            # power()       — fast exponentiation
```

### JavaScript challenges include:
- **Sorting:** Bubble, Merge, Quick sort
- **Recursion:** Fibonacci, Factorial, Flatten Array, Power
- **LeetCode-style:** Two Sum, Valid Parentheses, Reverse String, Contains Duplicate, FizzBuzz, Max Subarray (Kadane's)

---

## 🚀 Running the Code

**JavaScript** (requires Node.js):
```bash
node sorting/bubbleSort.js
node sorting/mergeSort.js
node sorting/quickSort.js
node recursion/recursionChallenges.js
node leetcode-style/leetcodeChallenges.js
```

**Java** (requires JDK):
```bash
cd java/sorting
javac BubbleSort.java && java BubbleSort
javac MergeSort.java && java MergeSort
javac QuickSort.java && java QuickSort

cd java/recursion
javac RecursionChallenges.java && java RecursionChallenges
```

---

## 📊 Complexity Overview

| Challenge | Time | Space |
|---|---|---|
| Bubble Sort | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n) |
| Quick Sort | O(n log n) avg | O(log n) |
| Fibonacci (memoized) | O(n) | O(n) |
| Factorial | O(n) | O(n) |
| Flatten Array | O(n) | O(n) |
| Two Sum | O(n) | O(n) |
| Valid Parentheses | O(n) | O(n) |
| Max Subarray | O(n) | O(1) |

---

## 🧠 Concepts Covered

- **Sorting**: Bubble, Merge, and Quick sort with full explanations
- **Recursion**: Base cases, memoization, divide & conquer
- **Hash Maps**: Used for O(n) lookups in Two Sum and duplicates detection
- **Stack**: Used in parentheses validation
- **Dynamic Programming**: Kadane's algorithm for max subarray

---

## 📌 Goals

- Write clean, well-commented code
- Include time & space complexity for every solution
- Test each function with edge cases

---

*Built as part of my journey to become a better developer. More challenges coming!*
