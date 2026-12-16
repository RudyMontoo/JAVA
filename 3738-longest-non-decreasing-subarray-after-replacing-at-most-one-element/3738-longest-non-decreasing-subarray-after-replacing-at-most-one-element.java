class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[][] dp = new int[n][3];
        dp[0][0] = dp[0][1] = dp[0][2] = 1;
        int ans = 1;

        for (int i = 1; i < n; i++) {
            // s = 0: no replacement
            dp[i][0] = nums[i-1] <= nums[i] ? dp[i-1][0] + 1 : 1;

            // s = 1: i is the replaced element
            dp[i][1] = dp[i-1][0] + 1;

            // s = 2: replacement used earlier, i is original
            dp[i][2] = dp[i][0];                                   // baseline
            if (nums[i-1] <= nums[i])
                dp[i][2] = Math.max(dp[i][2], dp[i-1][2] + 1);

            dp[i][2] = Math.max(dp[i][2], 2);                      // i-1 replaced, starts there

            if (i >= 2 && nums[i-2] <= nums[i])
                dp[i][2] = Math.max(dp[i][2], dp[i-2][0] + 2);     // bridge

            ans = Math.max(ans, Math.max(dp[i][1], dp[i][2]));
        }
        return ans;
    }
}