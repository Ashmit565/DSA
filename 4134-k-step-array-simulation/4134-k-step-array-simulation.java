class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] next = new int[nums.length];
        for (int step = 0; step < k; step++) {
            for (int i = 0; i < nums.length; i++) {
                next[i] = nums[i];
                if (i > 0 && nums[i] > nums[i - 1]) next[i]++;
                if (i + 1 < nums.length && nums[i] <= nums[i + 1]) next[i]--;
            }
            int[] old = nums;
            nums = next;
            next = old;
        }
        return nums;
    }
}