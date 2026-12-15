class Solution {
    public int climbStairs(int n) {
        int previous = 1;
        int ways = 1;
        for (int step = 2; step <= n; step++) {
            int next = previous + ways;
            previous = ways;
            ways = next;
        }
        return ways;
    }
}