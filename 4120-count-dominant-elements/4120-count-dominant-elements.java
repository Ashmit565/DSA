class Solution {
    public int countDominantElements(int[] nums) {
        int total = 0;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0, neighbors = 0;
            if (i > 0) {
                sum += nums[i - 1];
                neighbors++;
            }
            if (i + 1 < nums.length) {
                sum += nums[i + 1];
                neighbors++;
            }
            if (nums[i] * neighbors >= sum) total++;
        }
        return total;
    }
}