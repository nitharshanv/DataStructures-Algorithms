import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][0];
        }

        int[][] sortedIntervals = sortedIntervalsByStartvalue(intervals);
        List<int[]> merged = new ArrayList<>();
        int[] current = sortedIntervals[0];
        merged.add(current);

        for (int i = 1; i < sortedIntervals.length; i++) {
            int[] next = sortedIntervals[i];
            if (current[1] >= next[0]) {
                current[1] = Math.max(current[1], next[1]);
            } else {
                current = next;
                merged.add(current);
            }
        }
        return merged.toArray(new int[0][]);
    }

    public int[][] sortedIntervalsByStartvalue(int[][] unsortedinterval) {
        Arrays.sort(unsortedinterval, (a, b) -> Integer.compare(a[0], b[0]));
        return unsortedinterval;
    }
}
