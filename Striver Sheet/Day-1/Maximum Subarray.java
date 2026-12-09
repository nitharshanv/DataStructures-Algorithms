/*
Maximum Subarray
================

Given an integer array nums, find the contiguous subarray (containing at least one number) which has the largest sum and return its sum.
*/

class Solution {
    public int maxSubArray(int[] nums) {
        int maxsub = nums[0];
        int cursum = 0;
        for (int n : nums) {
            if (cursum < 0) {
                cursum = 0;
            }
            cursum += n;
            maxsub = Math.max(cursum, maxsub);
        }
        return maxsub;
    }
}
