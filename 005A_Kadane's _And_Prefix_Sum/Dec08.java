public class Dec08 {
    // ! ============= GFG. Minimum Sum Subarray ============
    // @ TC --> O(N)
    // @ SC --> O(1)
    public static int minSubarraySum(int[] nums) {
        int n = nums.length;
        int currSum = nums[0];
        int ans = nums[0];
        for (int i = 1; i < n; i++) {
            if (currSum > 0)
                currSum = nums[i];
            else
                currSum += nums[i];

            if (currSum < ans)
                ans = currSum;
        }
        return ans;
    }

    // ! ============= LC1749. Maximum Absolute Sum of Any Subarray ============
    // @ TC --> O(N)
    // @ SC --> O(1)
    public static int maxAbsoluteSum(int[] nums) {
        int n = nums.length;

        int max = 0;
        int min = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            max = Math.max(0, max + nums[i]);
            min = Math.min(0, min + nums[i]);

            ans = Math.max(0, Math.abs(max - min));
        }

        return ans;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC1749. Maximum Absolute Sum of Any Subarray ✅
// 2. GFG. Minimum Sum Subarray ✅