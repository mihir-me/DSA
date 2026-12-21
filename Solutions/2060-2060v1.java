class Solution {
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        Boolean[][][] memo = new Boolean[s1.length() + 1][s2.length() + 1][OFFSET * 2 + 1];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length(), m = s2.length();
        if (i == n && j == m) return diff == 0;

        int dIdx = diff + OFFSET;
        if (memo[i][j][dIdx] != null) return memo[i][j][dIdx];

        boolean ans = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    ans = true;
                    break;
                }
            }
        } else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    ans = true;
                    break;
                }
            }
        } else if (diff > 0) {
            if (j < m && dfs(s1, s2, i, j + 1, diff - 1, memo)) ans = true;
        } else if (diff < 0) {
            if (i < n && dfs(s1, s2, i + 1, j, diff + 1, memo)) ans = true;
        } else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }

        return memo[i][j][dIdx] = ans;
    }
}