class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0, max2 = 0, max3 = 0;
        long min1 = 0, min2 = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);
            if (val >= max1) {
                max3 = max2;
                max2 = max1;
                max1 = val;
            } else if (val >= max2) {
                max3 = max2;
                max2 = val;
            } else if (val >= max3) {
                max3 = val;
            }

            if (num < min1) {
                min2 = min1;
                min1 = num;
            } else if (num < min2) {
                min2 = num;
            }
        }

        long bestPair = Math.max(max1 * max2, min1 * min2);
        return bestPair * 100000L;
    }
}