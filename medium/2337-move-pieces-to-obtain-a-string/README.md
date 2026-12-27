# Move Pieces to Obtain a String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings `start` and `target`, both of length `n`. Each string consists **only** of the characters `'L'`, `'R'`, and `'_'` where:

- The characters 'L' and 'R' represent pieces, where a piece 'L' can move to the left only if there is a blank space directly to its left, and a piece 'R' can move to the right only if there is a blank space directly to its right.
- The character '_' represents a blank space that can be occupied by any of the 'L' or 'R' pieces.

Return `true` *if it is possible to obtain the string* `target`* by moving the pieces of the string *`start`* **any** number of times*. Otherwise, return `false`.

 

Original
Java
**Example 1:**

```
Input: start = "_L__R__R_", target = "L______RR"
Output: true
Explanation: We can obtain the string target from start by doing the following moves:
- Move the first piece one step to the left, start becomes equal to "L___R__R_".
- Move the last piece one step to the right, start becomes equal to "L___R___R".
- Move the second piece three steps to the right, start becomes equal to "L______RR".
Since it is possible to get the string target from start, we return true.

```

**Example 2:**

```
Input: start = "R_L_", target = "__LR"
Output: false
Explanation: The 'R' piece in the string start can move one step to the right to obtain "_RL_".
After that, no pieces can move anymore, so it is impossible to obtain the string target from start.

```

**Example 3:**

```
Input: start = "_R", target = "R_"
Output: false
Explanation: The piece in the string start can move only to the right, so it is impossible to obtain the string target from start.
```

 

**Constraints:**

- n == start.length == target.length
- 1 <= n <= 105
- start and target consist of the characters 'L', 'R', and '_'.

## Solution

**Language:** Java  
**Runtime:** 13 ms (beats 94.74%)  
**Memory:** 47.4 MB (beats 59.45%)  
**Submitted:** 2026-12-27T19:33:02.961Z  

```java
class Solution {
    public boolean canChange(String start, String target) {
        //L은 왼쪽으로만 이동 가능
        //R은 오른쪽으로만 이동가능
        //즉 R 오른쪽에 L이있거나 L 왼쪽에 R이 있으면 안됨
        //target R 보다 R이 더 오른쪽에 있거나 target L이 L이 더 왼쪽에있으면 false

        int n = start.length();
    
        int sIndex = 0;
        int tIndex = 0;

        while (sIndex < n || tIndex < n) {
            while (sIndex < n && start.charAt(sIndex) == '_') {
                sIndex++;
            }
            while (tIndex < n && target.charAt(tIndex) == '_') {
                tIndex++;
            }
            if ((tIndex == n && sIndex < n) || (sIndex == n && tIndex < n)) return false;
            if (tIndex == n && sIndex == n) break;
            char sCurrent = start.charAt(sIndex);
            char tCurrent = target.charAt(tIndex);
            if (sCurrent != tCurrent) return false;
            if (sCurrent == 'L' && tIndex > sIndex) return false;
            if (sCurrent == 'R' && sIndex > tIndex) return false;
            sIndex++;
            tIndex++;
        } 
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/move-pieces-to-obtain-a-string/)