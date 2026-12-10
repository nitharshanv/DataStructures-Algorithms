/*
Next Permutation
================

Rearrange the numbers into their lexicographically next greater permutation.
If no greater permutation exists, rearrange them into ascending order.
The operation is performed in place using constant extra space.
*/

class Solution {
    public void nextPermutation(int[] nums) {
        int pivot = nums.length - 2;

        // Find the rightmost position where the sequence starts increasing.
        // Everything to the right of this pivot is in non-increasing order.
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) {
            pivot--;
        }

        if (pivot >= 0) {
            // Find the rightmost value greater than the pivot. Because the
            // suffix is non-increasing, this is the smallest value that can
            // replace the pivot while making the permutation larger.
            int successor = nums.length - 1;
            while (nums[successor] <= nums[pivot]) {
                successor--;
            }

            // Place the successor at the pivot to get the next larger prefix.
            int temp = nums[pivot];
            nums[pivot] = nums[successor];
            nums[successor] = temp;
        }

        // The suffix was descending, so reversing it makes it ascending and
        // gives the smallest possible suffix. If no pivot existed, this
        // reverses the entire array to its lowest permutation.
        reverse(nums, pivot + 1, nums.length - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        // Swap matching elements from the two ends until the pointers meet.
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}
