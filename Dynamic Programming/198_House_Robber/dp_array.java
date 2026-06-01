public class dp_array {

    public static int robHelp(int[] nums, int index, int[] dp) {

        if (index < 0) {
            return 0;
        }

        if (dp[index] != -1) {

            return dp[index];
        }

        int val1 = nums[index] + robHelp(nums, index - 2, dp);
        int val2 = robHelp(nums, index - 1, dp);

        dp[index] = Math.max(val1, val2);
        return dp[index];

    }

    public static int rob(int[] nums) {

        int dp[] = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            dp[i] = -1;
        }
        return robHelp(nums, nums.length - 1, dp);

    }

    public static void main(String args[]) {
        int nums[] = { 1, 2, 3, 1 };
        System.out.println("Max Rob : " + rob(nums));
    }
}
