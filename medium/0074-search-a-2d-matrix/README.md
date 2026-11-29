# Search a 2D Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an `m x n` integer matrix `matrix` with the following two properties:

- Each row is sorted in non-decreasing order.
- The first integer of each row is greater than the last integer of the previous row.

Given an integer `target`, return `true` *if* `target` *is in* `matrix` *or* `false` *otherwise*.

You must write a solution in `O(log(m * n))` time complexity.

 

Original
Java
**Example 1:**

```
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
Output: true

```

**Example 2:**

```
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
Output: false

```

 

**Constraints:**

- m == matrix.length
- n == matrix[i].length
- 1 <= m, n <= 100
- -104 <= matrix[i][j], target <= 104

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.3 MB (beats 70.58%)  
**Submitted:** 2026-11-29T21:44:45.928Z  

```java
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int colLeft = 0;
        int colRight = matrix[0].length - 1;
        int rowLeft = 0;
        int rowRight = matrix.length - 1;
        while (colLeft <= colRight && rowLeft <= rowRight) {
            int midRow = rowLeft + (rowRight - rowLeft) / 2;
            int midCol = colLeft + (colRight - colLeft) / 2;
            if (matrix[midRow][midCol] == target) {
                return true;
            }
            if (matrix[midRow][matrix[0].length - 1] < target) {
                rowLeft = midRow + 1;
                colLeft = 0;
                colRight = matrix[0].length - 1;
                continue;
            } else if (matrix[midRow][0] > target) {
                rowRight = midRow - 1;
                colLeft = 0;
                colRight = matrix[0].length - 1;
                continue;
            }

            if (matrix[midRow][midCol] < target) {
                colLeft = midCol + 1;
            } else {
                colRight = midCol - 1;
            }
        }

        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/search-a-2d-matrix/)