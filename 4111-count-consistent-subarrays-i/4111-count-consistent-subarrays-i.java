class Solution {
    public int countConsistent(int[] nums) {
        int answer = nums.length;
        for (int start = 0; start < nums.length; start++) {
            int mask = nums[start];
            int smallest = mask;
            for (int end = start + 1; end < nums.length; end++) {
                mask &= nums[end];
                smallest = Math.min(smallest, nums[end]);
                if (mask == smallest) answer++;
            }
        }
        return answer;
    }
}