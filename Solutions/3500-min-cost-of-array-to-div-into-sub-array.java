class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        // suffixShiftCost[i] = sum of cost[i..n-1]
        long[] suffCost = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffCost[i] = suffCost[i + 1] + cost[i];
        }

        // dp[l] = min cost to split nums[l..n-1] when subarray index starts at 1
        // Using the Hint 2 identity: starting a subarray at l adds k * suffCost[l]
        // to every subsequent subarray's cost in the suffix.
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            for (int r = l; r < n; r++) {
                long firstSubarrayCost = (prefNum[r + 1] + k) * (prefCost[r + 1] - prefCost[l]);
                long shiftedRest = dp[r + 1] + k * (suffCost[r + 1]) * 0; // see note below
                long candidate = firstSubarrayCost + dp[r + 1] + k * (prefCost[n] - prefCost[r + 1]);
                if (candidate < dp[l]) {
                    dp[l] = candidate;
                }
            }
        }
        return dp[0];
    }
}