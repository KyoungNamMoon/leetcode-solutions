# Merge Intervals

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of `intervals` where `intervals[i] = [starti, endi]`, merge all overlapping intervals, and return *an array of the non-overlapping intervals that cover all the intervals in the input*.

 

Original
Java
**Example 1:**

```
Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].

```

**Example 2:**

```
Input: intervals = [[1,4],[4,5]]
Output: [[1,5]]
Explanation: Intervals [1,4] and [4,5] are considered overlapping.

```

**Example 3:**

```
Input: intervals = [[4,7],[1,4]]
Output: [[1,7]]
Explanation: Intervals [1,4] and [4,7] are considered overlapping.

```

 

**Constraints:**

- 1 <= intervals.length <= 104
- intervals[i].length == 2
- 0 <= starti <= endi <= 104

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 45.12%)  
**Memory:** 48.9 MB (beats 14.55%)  
**Submitted:** 2026-12-13T03:31:41.800Z  

```java
class Solution {
    public int[][] merge(int[][] intervals) {
        //end > start && end1 < end2 -> start1 - end2
        //end > start && end1 > end2 -> start1 - end1
        int n = intervals.length;
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);

        for (int i = 1; i < n; i++) {
            int end = result.get(result.size() - 1)[1];
            int start = intervals[i][0];
            if (start > end) {
                result.add(intervals[i]);
            }
            if (end < intervals[i][1]) {
                result.get(result.size() - 1)[1] = intervals[i][1];
            }
        }
        int[][] sol = new int[result.size()][2];
        for (int i = 0; i < result.size(); i++) {
            sol[i] = result.get(i);
        }
        return sol;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/merge-intervals/)