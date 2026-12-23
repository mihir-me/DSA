class Solution {
    public long appealSum(String s) {
        boolean[] seen = new boolean[26];
        long count = 0;

        for (char c : s.toCharArray()) {
            if (!seen[c - 'a']) {
                seen[c - 'a'] = true;
                count++;
            }
        }

        return count;
    }
}