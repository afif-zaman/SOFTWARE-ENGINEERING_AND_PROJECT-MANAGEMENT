## PC #2

## Student Information

**Student Name:** Afif Zaman  
**Student ID:** IT23059  
**Course:** Software Engineering and Project Management  
**Language:** Java

## Problems

This repository contains separate Java solutions for the two problems from MBSTU-ICT 21st PC#2 (December 6, 2026).

### Problem A — Numbers on the Board
- Source: `ProblemA_NumbersOnTheBoard/Main.java`
- Approach: For each possible number that can remain as the beautiful number, use subset-sum dynamic programming to find the minimum number of other values to erase.
- Input: `t`, followed by `t` pairs `l r`.
- Output: Minimum number of erased values for each test case.

### Problem B — Palindrome Maker
- Source: `ProblemB_PalindromeMaker/Main.java`
- Approach: Interval dynamic programming calculates the minimum insertions needed. Reconstruction chooses the lexicographically smallest palindrome among the minimum-length choices.
- Input: `t`, followed by `t` strings.
- Output: `Case i: N Y`, where `N` is the number of inserted characters and `Y` is the resulting palindrome.

## Sample verification

Both programs were compiled and tested against the sample input/output provided in the respective problem statements.
