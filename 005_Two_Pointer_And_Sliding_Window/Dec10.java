public class Dec10 {
    // ! ============= LC1004. Max Consecutive Ones III =============
    // @ TC --> O(N)
    // @ SC --> O(1)
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int mini = Integer.MAX_VALUE;
        int sum = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            while (sum >= target) {
                mini = Math.min(mini, i - j + 1);
                sum -= nums[j++];
            }
        }

        if (mini == Integer.MAX_VALUE)
            return 0;
        return mini;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC1004. Max Consecutive Ones III ✅