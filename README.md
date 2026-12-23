# DSA Preparation in Java

A structured Java repository for my Data Structures and Algorithms preparation using two study plans:

- **[LeetCode Top Interview 150](https://leetcode.com/studyplan/top-interview-150/)** — focused practice on common interview problems and patterns.
- **[Striver A2Z DSA Course/Sheet](https://takeuforward.org/strivers-a2z-dsa-course/strivers-a2z-dsa-course-sheet-2/)** — a topic-by-topic path to build DSA fundamentals from the basics to advanced problem solving.

I am following both tracks together. Some concepts and problems overlap, but I use each sheet for a different purpose: LeetCode 150 for interview-focused practice and Striver A2Z for structured topic coverage.

The goal is not simply to increase the number of solved problems. It is to understand the logic, recognize patterns, compare approaches, and become better at solving unfamiliar problems.

## Goals

- Build strong Data Structures and Algorithms fundamentals.
- Follow both LeetCode 150 and Striver A2Z in a consistent way.
- Understand brute-force solutions before moving to optimized approaches.
- Recognize reusable problem-solving patterns.
- Write clean, readable, and efficient Java code.
- Analyze time and space complexity.
- Keep notes and solutions easy to revise before interviews.

## Tech Stack

- **Language:** Java
- **Java version:** 21
- **IDE:** Spring Tool Suite (STS) / IntelliJ IDEA / VS Code
- **Practice platforms:** LeetCode and Striver A2Z
- **Focus:** DSA, problem-solving, and technical interview preparation

## Study Plans

### 1. LeetCode Top Interview 150

I use this track to practice frequently asked interview problems and strengthen my ability to apply known patterns.

Progress is tracked by the LeetCode study-plan topics:

| Topic | Status |
|---|---|
| Array / String | In Progress |
| Two Pointers | Pending |
| Sliding Window | Pending |
| Matrix | Pending |
| Hashmap | In Progress |
| Intervals | Pending |
| Stack | Pending |
| Linked List | Pending |
| Binary Tree General | Pending |
| Binary Tree BFS | Pending |
| Binary Search Tree | Pending |
| Graph General | Pending |
| Graph BFS | Pending |
| Trie | Pending |
| Backtracking | Pending |
| Divide & Conquer | Pending |
| Kadane's Algorithm | Pending |
| Binary Search | In Progress |
| Heap / Priority Queue | Pending |
| Bit Manipulation | Pending |
| Math | Pending |
| 1D DP | Pending |
| Multidimensional DP | Pending |

### 2. Striver A2Z DSA Sheet

I use this track to learn DSA topic by topic, starting with the fundamentals and gradually moving to advanced topics.

Progress is tracked independently from LeetCode 150 so that completing an overlapping problem in one track does not accidentally mark the other track as complete.

| Topic / Section | Status |
|---|---|
| Learn the Basics | In Progress |
| Sorting | Pending |
| Arrays | Pending |
| Binary Search | In Progress |
| Strings | Pending |
| Linked List | Pending |
| Recursion | Pending |
| Bit Manipulation | Pending |
| Stack and Queues | Pending |
| Sliding Window and Two Pointers | Pending |
| Heaps | Pending |
| Greedy Algorithms | Pending |
| Binary Trees | Pending |
| Binary Search Trees | Pending |
| Graphs | Pending |
| Dynamic Programming | Pending |
| Tries | Pending |

> Update each status as you work through the corresponding section. The topic names are used as a high-level tracker; follow the current Striver sheet for its exact problem order.

## Problems and Solutions

Keep solutions grouped by study plan, then by topic. This makes it easier to identify which track a problem belongs to and to revise overlapping patterns.

### LeetCode 150 — Current solutions

#### HashMap

| # | Problem | Pattern | Solution |
|---|---|---|---|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | HashMap | [View Code](./src/leetcode150/hashMap/TwoSum/) |
| 202 | [Happy Number](https://leetcode.com/problems/happy-number/) | HashSet / Cycle Detection | [View Code](./src/leetcode150/hashMap/HappyNumber/) |
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | HashMap / Sorting | [View Code](./src/leetcode150/hashMap/GroupAnagrams/) |

### Striver A2Z — Solutions

Add solutions here as you work through the sheet.

| Topic | Problem | Pattern | Solution |
|---|---|---|---|
| Binary Search | Add problem name | Add pattern | Add solution path |

*The solution paths above are an organizational convention. Adjust them to match the actual package and folder names in the project.*

## My Problem-Solving Approach

For every problem, I try to follow this process:

1. **Understand the problem:** Explain the input, expected output, constraints, and edge cases in my own words.
2. **Identify the pattern:** Decide which data structure or algorithm may apply.
3. **Start with brute force:** Build the simplest correct approach first.
4. **Improve the approach:** Identify repeated work and look for a more efficient solution.
5. **Dry run:** Trace the logic manually with a small example.
6. **Implement in Java:** Write readable code and use meaningful variable names.
7. **Analyze complexity:** Explain time and space complexity.
8. **Test edge cases:** Check empty input, one element, duplicates, negative values, and boundary conditions where relevant.
9. **Revise:** Re-solve difficult problems without looking at the original solution.

## Suggested Repository Structure

```text
dsa-preparation/
│
├── README.md
├── dsa-preparation.iml
│
└── src/
    ├── leetcode150/
    │   ├── arrayString/
    │   ├── twoPointers/
    │   ├── slidingWindow/
    │   ├── matrix/
    │   ├── hashMap/
    │   │   ├── TwoSum/
    │   │   ├── HappyNumber/
    │   │   └── GroupAnagrams/
    │   ├── intervals/
    │   ├── stack/
    │   ├── linkedList/
    │   ├── binaryTree/
    │   ├── binarySearchTree/
    │   ├── graph/
    │   ├── trie/
    │   ├── backtracking/
    │   ├── divideAndConquer/
    │   ├── binarySearch/
    │   ├── heap/
    │   ├── bitManipulation/
    │   ├── math/
    │   └── dynamicProgramming/
    │
    └── striverA2Z/
        ├── basics/
        ├── sorting/
        ├── arrays/
        ├── binarySearch/
        ├── strings/
        ├── linkedList/
        ├── recursion/
        ├── bitManipulation/
        ├── stackAndQueues/
        ├── slidingWindowTwoPointers/
        ├── heaps/
        ├── greedy/
        ├── binaryTrees/
        ├── binarySearchTrees/
        ├── graphs/
        ├── dynamicProgramming/
        └── tries/
```

## Learning Philosophy

> Don't memorize solutions. Understand the pattern behind the problem.

I want to become better at reasoning through a problem, selecting an appropriate approach, and explaining why that approach works. Solving more problems is useful only when it improves that ability.

## Progress Checklist

- [ ] Complete the LeetCode Top Interview 150 study plan.
- [ ] Complete the Striver A2Z DSA sheet.
- [ ] Revisit and re-solve difficult problems.
- [ ] Maintain notes for important patterns and mistakes.
- [ ] Improve the ability to explain brute-force and optimized approaches.
- [ ] Practice discussing complexity and edge cases in interview-style explanations.

---

**Consistency over perfection. Understand the pattern, then solve the problem.**
