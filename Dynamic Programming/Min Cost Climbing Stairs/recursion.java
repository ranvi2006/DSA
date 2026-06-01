public class recursion {

    public static int minCostClimbingStairsHelp(int[] cost, int index) {

        if (index < 0) {
            return 0;
        }

        // take step 1
        int step1_val = minCostClimbingStairsHelp(cost, index - 1);
        // take step 2
        int step2_val = minCostClimbingStairsHelp(cost, index - 2);

        return Math.min(step1_val, step2_val) + cost[index];
    }

    public static int minCostClimbingStairs(int[] cost) {

        return Math.min(minCostClimbingStairsHelp(cost, cost.length - 1),
                minCostClimbingStairsHelp(cost, cost.length - 2));
    }

    public static void main(String args[]) {

        int nums[] = { 1, 100, 1, 1, 1, 100, 1, 1, 100, 1 };
        System.out.println("Min Cost : " + minCostClimbingStairs(nums));

    }

}
