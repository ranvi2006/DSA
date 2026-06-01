public class recursion {

    public static int robHelp(int[] nums, int index) {

        if (index < 0) {
            return 0;
        }

        // include the value
        int val1 = nums[index] + robHelp(nums, index - 2);

        // not include
        int val2 = robHelp(nums, index - 1);

        return Math.max(val1, val2);
    }

    public static int rob(int[] nums) {

        return robHelp(nums, nums.length - 1);
    }

    public static void main(String args[]) {

        int nums[] = { 1, 2, 3, 1 };
        System.out.println("Max Rob : " + rob(nums));

    }

}
