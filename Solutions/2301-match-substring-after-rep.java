class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];
        for (int i = 0; i < 128; i++) {
            allowed[i][i] = true;
        }
        for (char[] m : mappings) {
            allowed[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();
        for (int i = 0; i <= n - m; i++) {
            boolean ok = true;
            for (int j = 0; j < m; j++) {
                char subCh = sub.charAt(j);
                char sCh = s.charAt(i + j);
                if (!allowed[subCh][sCh]) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return true;
            }
        }
        return false;
    }
}