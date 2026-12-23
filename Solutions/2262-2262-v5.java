class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long ans = 0;

        for (int i = n - 1; i >= 0; i--) {
            int c = s.charAt(i) - 'a';
            ans += (long) (i + 1) * (last[c] - i);
            last[c] = i;
        }

        return ans;
    }
}