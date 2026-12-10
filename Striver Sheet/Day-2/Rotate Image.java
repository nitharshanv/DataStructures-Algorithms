/*
Rotate Image
============

Rotate an n x n matrix 90 degrees clockwise in place, without allocating
another matrix.
*/

class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // Transpose the matrix: values above and below the main diagonal
        // exchange positions. This changes rows into columns.
        for (int row = 0; row < n; row++) {
            for (int column = row + 1; column < n; column++) {
                int temp = matrix[row][column];
                matrix[row][column] = matrix[column][row];
                matrix[column][row] = temp;
            }
        }

        // Reverse each transposed row to turn the transpose into a
        // 90-degree clockwise rotation.
        for (int row = 0; row < n; row++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = matrix[row][left];
                matrix[row][left] = matrix[row][right];
                matrix[row][right] = temp;
                left++;
                right--;
            }
        }
    }
}
