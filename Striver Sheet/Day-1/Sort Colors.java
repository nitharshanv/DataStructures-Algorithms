class Solution {
    public void sortColors(int[] nums) {
        int countzero = 0;
        int countone = 0;
        int counttwo = 0;
        for (int i : nums) {
            if (i == 0) {
                countzero++;
            } else if (i == 1) {
                countone++;
            } else {
                counttwo++;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (countzero > 0) {
                nums[i] = 0;
                countzero--;
            } else if (countone > 0) {
                nums[i] = 1;
                countone--;
            } else {
                nums[i] = 2;
                counttwo--;
            }
        }
    }
}
