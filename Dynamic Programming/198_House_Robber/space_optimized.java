public class space_optimized {
    public static int rob(int[] nums) {

        int[] dp = new int[nums.length];
        // base class

        dp[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int val1; // include
            int val2; // exclude

            // exclude
            val2 = dp[i - 1];

            // include

            if (i != 1) {
                val1 = nums[i] + dp[i - 2];
            } else {
                val1 = nums[i];
            }

            dp[i] = Math.max(val1, val2);

        }

        return dp[dp.length - 1];
    }

    public static void main(String args[]) {
        int nums[] = { 2, 7, 9, 3, 19 };
        System.out.println("Max Rob : " + rob(nums));
    }
}
