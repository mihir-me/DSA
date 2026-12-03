import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;
        int[] itemGroup = new int[n];
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                itemGroup[i] = totalGroups++;
            } else {
                itemGroup[i] = group[i];
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                int gPrev = itemGroup[prev];
                int gCurr = itemGroup[curr];
                if (gPrev != gCurr) {
                    groupGraph.get(gPrev).add(gCurr);
                    groupIndegree[gCurr]++;
                }
            }
        }

        List<Integer> sortedItems = topoSort(itemGraph, itemIndegree, n);
        if (sortedItems.size() < n) {
            return new int[0];
        }

        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree, totalGroups);
        if (sortedGroups.size() < totalGroups) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : sortedItems) {
            groupedItems.computeIfAbsent(itemGroup[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> itemsInGroup = groupedItems.get(g);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int count) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}