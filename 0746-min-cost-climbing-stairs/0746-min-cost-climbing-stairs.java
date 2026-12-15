class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int twoStepsBack = 0;
        int oneStepBack = 0;
        for (int step = 2; step <= cost.length; step++) {
            int cheapest = Math.min(twoStepsBack + cost[step - 2],
                                    oneStepBack + cost[step - 1]);
            twoStepsBack = oneStepBack;
            oneStepBack = cheapest;
        }
        return oneStepBack;
    }
}