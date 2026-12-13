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