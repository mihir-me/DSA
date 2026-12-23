class Solution {
    public long appealSum(String s) {
        boolean[] seen = new boolean[26];
        long ans = 0;
        int distinct = 0;

        for (char c : s.toCharArray()) {
            if (!seen[c - 'a']) {
                seen[c - 'a'] = true;
                distinct++;
            }
            ans += distinct;
        }

        return ans;
    }
}