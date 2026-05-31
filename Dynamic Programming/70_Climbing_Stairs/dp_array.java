package climbing_stairs;

public class dp_array {

    public static int helpClimbStairs(int n, int dp[]) {

        if (n < 0) {
            return 0;
        }

        if (dp[n] != 0) {
            return dp[n];
        }

        dp[n] = helpClimbStairs(n - 1, dp) + helpClimbStairs(n - 2, dp);
        return dp[n];
    }

    public static int climbStairs(int n) {

        int dp[] = new int[n + 1];

        // base case
        dp[0] = 1;
        return helpClimbStairs(n, dp);
    }

    public static void main(String args[]) {
        System.out.println("Total ways : " + climbStairs(6));
    }

}
