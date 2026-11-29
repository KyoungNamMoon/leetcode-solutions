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