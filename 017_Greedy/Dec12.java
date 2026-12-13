public class Dec12 {
    // ! ============= LC179. Largest Number ============
    // @ TC --> O(N)
    // @ SC --> O(N)
    public static boolean jumpGameI(int[] nums) {
        Boolean[] dp = new Boolean[nums.length + 1];
        return jumpHelper(nums, 0, dp);
    }

    public static boolean jumpHelper(int[] nums, int i, Boolean[] dp) {
        if (i >= nums.length - 1)
            return true;

        if (dp[i] != null)
            return dp[i];

        for (int j = 1; j <= nums[i]; j++) {
            if (jumpHelper(nums, i + j, dp))
                return dp[i] = true;
        }

        return dp[i] = false;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC179. Largest Number ✅