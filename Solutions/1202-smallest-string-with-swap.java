class Solution {
    int[] p;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        for (List<Integer> pair : pairs) p[find(pair.get(0))] = find(pair.get(1));

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(find(i), k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        char[] res = new char[n];
        for (int i = 0; i < n; i++) {
            res[i] = map.get(find(i)).poll();
        }
        return new String(res);
    }

    int find(int x) {
        return p[x] == x ? x : (p[x] = find(p[x]));
    }
}