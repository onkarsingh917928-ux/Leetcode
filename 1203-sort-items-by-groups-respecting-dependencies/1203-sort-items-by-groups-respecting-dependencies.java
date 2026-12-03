
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Graphs and indegree arrays
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Build both graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort for items
        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        // Topological sort for groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }

        // Store items according to their groups
        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // Construct final answer
        int[] ans = new int[n];
        int idx = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                ans[idx++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size
    ) {
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}
