class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] firstPos = new int[n];
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            while (tIdx < m && t.charAt(tIdx) != s.charAt(i)) {
                tIdx++;
            }
            firstPos[i] = tIdx;
            if (tIdx < m) {
                tIdx++;
            }
        }

        if (n > 0 && firstPos[n - 1] < m) {
            return true;
        }

        int[] lastPos = new int[n];
        int rIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (rIdx >= 0 && t.charAt(rIdx) != s.charAt(i)) {
                rIdx--;
            }
            lastPos[i] = rIdx;
            if (rIdx >= 0) {
                rIdx--;
            }
        }

        for (int i = 0; i < n; i++) {
            int leftBound = (i == 0) ? -1 : firstPos[i - 1];
            int rightBound = (i == n - 1) ? m : lastPos[i + 1];
            if (leftBound < m && rightBound >= 0 && rightBound - leftBound >= 2) {
                return true;
            }
        }

        return false;
    }
}