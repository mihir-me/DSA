class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long ans = 0;
        long current = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            current += i - last[c];
            ans += current;

            last[c] = i;
        }

        return ans;
    }
}