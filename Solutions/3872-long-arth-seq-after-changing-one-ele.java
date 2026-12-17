import java.util.*;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // rightStart[i] maps difference d -> length of arithmetic subarray starting at i with diff d
        @SuppressWarnings("unchecked")
        Map<Integer, Integer>[] rightStart = new HashMap[n];
        for (int i = 0; i < n; i++) {
            rightStart[i] = new HashMap<>();
        }

        int ans = 2;
        for (int i = n - 2; i >= 0; i--) {
            int d = nums[i + 1] - nums[i];
            int len = 1 + rightStart[i + 1].getOrDefault(d, 1);
            rightStart[i].put(d, len);
            ans = Math.max(ans, len);
        }

        // leftEnd[i] maps difference d -> length of arithmetic subarray ending at i with diff d
        @SuppressWarnings("unchecked")
        Map<Integer, Integer>[] leftEnd = new HashMap[n];
        for (int i = 0; i < n; i++) {
            leftEnd[i] = new HashMap<>();
        }

        for (int i = 0; i < n; i++) {
            // Option A: Extend an existing arithmetic subarray ending at i - 1 by 1
            if (i > 0) {
                int maxLeft = 1;
                for (int len : leftEnd[i - 1].values()) {
                    maxLeft = Math.max(maxLeft, len);
                }
                ans = Math.max(ans, maxLeft + 1);
            }

            // Option B: Extend an existing arithmetic subarray starting at i + 1 by 1
            if (i + 1 < n) {
                int maxRight = 1;
                for (int len : rightStart[i + 1].values()) {
                    maxRight = Math.max(maxRight, len);
                }
                ans = Math.max(ans, maxRight + 1);
            }

            // Option C: Bridge i - 1 and i + 1 by replacing nums[i]
            if (i > 0 && i + 1 < n) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int lLen = leftEnd[i - 1].getOrDefault(d, 1);
                    int rLen = rightStart[i + 1].getOrDefault(d, 1);
                    ans = Math.max(ans, lLen + rLen + 1);
                }
            }

            // Update leftEnd[i] after using i - 1's state
            if (i > 0) {
                int d = nums[i] - nums[i - 1];
                int len = 1 + leftEnd[i - 1].getOrDefault(d, 1);
                leftEnd[i].put(d, len);
                ans = Math.max(ans, len);
            }
        }

        return ans;
    }
}