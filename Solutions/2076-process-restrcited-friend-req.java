class Solution {
    private static class DSU {
        private final int[] parent;
        private final int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void unionRoots(int r1, int r2) {
            if (r1 == r2) return;
            if (rank[r1] < rank[r2]) {
                parent[r1] = r2;
            } else if (rank[r1] > rank[r2]) {
                parent[r2] = r1;
            } else {
                parent[r2] = r1;
                rank[r1]++;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int ru = dsu.find(requests[j][0]);
            int rv = dsu.find(requests[j][1]);

            if (ru == rv) {
                ans[j] = true;
                continue;
            }

            boolean canMerge = true;
            for (int[] r : restrictions) {
                int rx = dsu.find(r[0]);
                int ry = dsu.find(r[1]);
                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                dsu.unionRoots(ru, rv);
                ans[j] = true;
            } else {
                ans[j] = false;
            }
        }

        return ans;
    }
}