import java.util.HashSet;
import java.util.Set;

/*
Set Matrix Zeroes
=================

If a matrix element is zero, set every element in its row and column to zero.
This solution modifies the matrix in place and uses sets to record the rows
and columns that must be cleared.
*/

class Solution {
    public void setZeroes(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return;
        }

        int rows = matrix.length;
        int columns = matrix[0].length;
        Set<Integer> zeroRows = new HashSet<>();
        Set<Integer> zeroColumns = new HashSet<>();

        // First record every row and column containing an original zero.
        // Keeping this pass separate prevents newly written zeros from being
        // mistaken for zeros in the input.
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (matrix[row][column] == 0) {
                    zeroRows.add(row);
                    zeroColumns.add(column);
                }
            }
        }

        // Clear cells whose row or column was marked during the first pass.
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (zeroRows.contains(row) || zeroColumns.contains(column)) {
                    matrix[row][column] = 0;
                }
            }
        }
    }
}
