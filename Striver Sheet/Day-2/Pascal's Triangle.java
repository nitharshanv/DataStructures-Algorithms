import java.util.ArrayList;
import java.util.List;

/*
Pascal's Triangle
=================

Return the first numRows of Pascal's triangle. Each interior value is the
sum of the two values directly above it.
*/

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        // With zero requested rows, there is no first row to add.
        if (numRows == 0) {
            return triangle;
        }

        // The top of Pascal's triangle always starts with a single 1.
        List<Integer> firstRow = new ArrayList<>();
        firstRow.add(1);
        triangle.add(firstRow);

        // Build every later row using the row immediately above it.
        for (int rowIndex = 1; rowIndex < numRows; rowIndex++) {
            List<Integer> previousRow = triangle.get(rowIndex - 1);
            List<Integer> row = new ArrayList<>();

            // Every row begins and ends with 1.
            row.add(1);

            // Each interior value is the sum of adjacent values in the
            // previous row.
            for (int column = 1; column < previousRow.size(); column++) {
                row.add(previousRow.get(column - 1) + previousRow.get(column));
            }

            row.add(1);
            triangle.add(row);
        }

        return triangle;
    }
}
