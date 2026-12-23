class Solution {
    public long appealSum(String s) {
        long ans = s.length();

        for (int i = 0; i < s.length() - 1; i++) {
            ans += s.charAt(i) == s.charAt(i + 1) ? 1 : 2;
        }

        return ans;
    }
}