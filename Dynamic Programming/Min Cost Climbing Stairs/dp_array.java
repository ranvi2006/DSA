class Solution {
    public static int minCostClimbingStairsHelp(int[] cost, int index, int[] dp) {

        if (index < 0) {
            return 0;
        }

        if (dp[index] != -1) {
            return dp[index];
        }
        // take step 1
        int step1_val = minCostClimbingStairsHelp(cost, index - 1, dp);
        // take step 2
        int step2_val = minCostClimbingStairsHelp(cost, index - 2, dp);
        dp[index] = Math.min(step1_val, step2_val) + cost[index];
        return dp[index];
    }

    public static int minCostClimbingStairs(int[] cost) {

        int dp[] = new int[cost.length];
        for (int i = 0; i < dp.length; i++) {
            dp[i] = -1;
        }

        return Math.min(minCostClimbingStairsHelp(cost, cost.length - 1, dp),
                minCostClimbingStairsHelp(cost, cost.length - 2, dp));
    }
}