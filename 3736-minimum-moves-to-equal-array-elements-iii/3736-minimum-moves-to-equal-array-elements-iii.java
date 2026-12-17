class Solution {
    public int minMoves(int[] nums) {
        int target = nums[0];
        for (int value : nums) target = Math.max(target, value);
        int moves = 0;
        for (int value : nums) moves += target - value;
        return moves;
    }
}