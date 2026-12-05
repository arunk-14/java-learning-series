# Java DSA & Algorithmic Patterns

A structured, pattern-driven archive of Data Structures and Algorithms (DSA) implementations in Java. Each solution prioritizes optimal time and space complexity ($O(N)$ linear scans, $O(1)$ in-place mutations, and frequency arrays over heavy object allocations) with self-contained test harnesses in `main`.

---

## Repository Structure

```text
├── assets/
│   └── roadmap.png          # Visual DSA roadmap banner
├── docs/
│   └── index.html           # Interactive GitHub Pages roadmap dashboard
├── StringsLessons/          # String fundamentals, two-pointer scans, and ASCII frequency maps (8 files)
├── ArraysLessons/           # 1D/2D arrays, Kadane's algorithm, greedy scans, and matrix transforms (11 files)
├── SlidingWindowLessons/    # Fixed-size sliding window patterns and frequency-tracked windows (5 files)
├── PATTERNS.md              # Reusable Java templates & complexity cheat sheet
└── README.md                # Repository index & milestone tracker
```

---

## Study Roadmap

## Study Roadmap

[![Java DSA Study Roadmap](./assets/roadmap.png)](https://arunk-14.github.io/java-learning-series/)

> **[🚀 Open Interactive Roadmap Dashboard →](https://arunk-14.github.io/java-learning-series/)** *(Click nodes & check off problems live)*

- [x] **Strings & Frequency** (`StringsLessons` — 8 files)
- [x] **1D/2D Arrays & Two Pointers** (`ArraysLessons` — 11 files)
- [x] **Fixed Sliding Window** (`SlidingWindowLessons` — 5 files)
- [ ] **Phase 1: Variable Sliding Window** (`SlidingWindowLessons` — LC 3, 1004, 209, 424, 76)
- [ ] **Phase 2: Hashing & Prefix Sums** (`HashingLessons` — LC 1, 49, 238, 560, 128)
- [ ] **Phase 3: Binary Search & Stack** (`BinarySearchLessons` / `StackLessons` — LC 704, 33, 875, 20, 739)

---

## Problem Index

### 1. `StringsLessons` (8 Files)

| File | Problem / Topic | Core Pattern | Time | Space |
| :--- | :--- | :--- | :---: | :---: |
| `StringsBasics.java` | Java Fundamentals | String immutability, indexing, comparison | — | — |
| `StringBuilderBasics.java` | Java Fundamentals | Mutable character buffer operations | — | — |
| `FirstUniqueCharacter.java` | [LC 387 — First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/) | Two-pass ASCII `int[26]` frequency count | $O(N)$ | $O(1)$ |
| `LongestCommonPrefix.java` | [LC 14 — Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | Prefix narrowing / vertical character scan | $O(S)$ | $O(1)$ |
| `Pallindrome.java` | [LC 125 — Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Converging two pointers + alphanumeric filter | $O(N)$ | $O(1)$ |
| `ReverseString.java` | [LC 344 — Reverse String](https://leetcode.com/problems/reverse-string/) | In-place converging two-pointer swap | $O(N)$ | $O(1)$ |
| `ReverseWords.java` | [LC 151 — Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/) | Trim, regex split, reverse `StringBuilder` | $O(N)$ | $O(N)$ |
| `ValidAnagram.java` | [LC 242 — Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Single-pass balanced `int[26]` frequency delta | $O(N)$ | $O(1)$ |

---

### 2. `ArraysLessons` (11 Files)

| File | Problem / Topic | Core Pattern | Time | Space |
| :--- | :--- | :--- | :---: | :---: |
| `Arraysbasics.java` | Java Fundamentals | 1D array initialization, `Scanner` I/O, traversal | — | — |
| `ArraySearch.java` | 1D Linear Search | Single-pass sequential index lookup | $O(N)$ | $O(1)$ |
| `ArraysTwoDimensionBasica.java` | 2D Matrix Basics | Row-major nested traversal & coordinate search | $O(R \cdot C)$ | $O(1)$ |
| `MatrixDiagonalSum.java` | [LC 1572 — Matrix Diagonal Sum](https://leetcode.com/problems/matrix-diagonal-sum/) | Primary + secondary diagonal indexing (`i != col`) | $O(N)$ | $O(1)$ |
| `MaximumSubarray.java` | [LC 53 — Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Kadane's algorithm (running subarray sum) | $O(N)$ | $O(1)$ |
| `Maxprofit.java` | [LC 121 — Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Running minimum + greedy max delta | $O(N)$ | $O(1)$ |
| `MoveZeroes.java` | [LC 283 — Move Zeroes](https://leetcode.com/problems/move-zeroes/) | In-place read/write two pointers + zero fill | $O(N)$ | $O(1)$ |
| `RemoveDupeElements.java` | [LC 26 — Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | In-place read/write two pointers | $O(N)$ | $O(1)$ |
| `RichestCustomer.java` | [LC 1672 — Richest Customer Wealth](https://leetcode.com/problems/richest-customer-wealth/) | Row-wise 2D matrix summation | $O(R \cdot C)$ | $O(1)$ |
| `RotateImage.java` | [LC 48 — Rotate Image](https://leetcode.com/problems/rotate-image/) | In-place upper-triangle transpose + row reverse | $O(N^2)$ | $O(1)$ |
| `TransposeMatrix.java` | [LC 867 — Transpose Matrix](https://leetcode.com/problems/transpose-matrix/) | Rectangular coordinate swap (`result[j][i]`) | $O(R \cdot C)$ | $O(R \cdot C)$ |

---

### 3. `SlidingWindowLessons` (5 Files)

| File | Problem / Topic | Core Pattern | Time | Space |
| :--- | :--- | :--- | :---: | :---: |
| `FindAllAnagrams.java` | [LC 438 — Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) | Fixed window (`k`) + `int[26]` frequency match | $O(N)$ | $O(1)$ |
| `MaxAverageSubarray.java` | [LC 643 — Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | Fixed window (`k`) + running sum | $O(N)$ | $O(1)$ |
| `PermutationString.java` | [LC 567 — Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Fixed window (`k`) + `int[26]` early-exit match | $O(N)$ | $O(1)$ |
| `MinimumRecolors.java` | [LC 2379 — Minimum Recolors for K Consecutive Black Blocks](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/) | Fixed window (`k`) + `'W'` replacement tracking | $O(N)$ | $O(1)$ |
| `MaxVowels.java` | [LC 1456 — Maximum Number of Vowels in a Substring](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) | Fixed window (`k`) + active vowel counter | $O(N)$ | $O(1)$ |

---

## Running Locally

Every class contains a `main` method with sample test cases and expected outputs.

```bash
# Compile any package
javac SlidingWindowLessons/MaxVowels.java

# Run from the repository root
java SlidingWindowLessons.MaxVowels
```