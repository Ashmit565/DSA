class Solution {
    public int absDifference(int[] nums, int k) {
        java.util.Arrays.sort(nums);
        int difference = 0;
        for (int i = 0; i < k; i++) {
            difference += nums[nums.length - 1 - i] - nums[i];
        }
        return difference;
    }
}