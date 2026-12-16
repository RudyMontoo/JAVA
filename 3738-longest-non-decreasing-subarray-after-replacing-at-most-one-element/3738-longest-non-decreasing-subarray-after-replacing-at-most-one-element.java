class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[][] dp = new int[n][3];
        for (int[] row : dp) Arrays.fill(row, -1);

        int ans = 1;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, g(i, 0, nums, dp));
            ans = Math.max(ans, g(i, 1, nums, dp));
            ans = Math.max(ans, g(i, 2, nums, dp));
        }
        return ans;
    }

    // g(i, s): longest valid subarray ending at i
    // s = 0: no replacement used
    // s = 1: i itself is the replaced element
    // s = 2: replacement used earlier, i is original
    int g(int i, int s, int[] nums, int[][] dp) {
        if (i == 0) return 1;
        if (dp[i][s] != -1) return dp[i][s];                       // Check

        int res;
        if (s == 0) {
            res = nums[i-1] <= nums[i] ? g(i-1, 0, nums, dp) + 1 : 1;
        } else if (s == 1) {
            res = g(i-1, 0, nums, dp) + 1;
        } else {
            res = g(i, 0, nums, dp);                               // baseline

            if (nums[i-1] <= nums[i])                              // replacement was before i-1
                res = Math.max(res, g(i-1, 2, nums, dp) + 1);

            res = Math.max(res, 2);                                // i-1 replaced, subarray starts there

            if (i >= 2 && nums[i-2] <= nums[i])                    // i-1 replaced, bridges i-2 and i
                res = Math.max(res, g(i-2, 0, nums, dp) + 2);
        }
        return dp[i][s] = res;                                     // Cache + Return
    }
}