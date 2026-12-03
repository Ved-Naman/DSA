class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = n + m;
        List<Integer>[] groupItems = new List[totalGroups];
        int[] itemInDegree = new int[n];
        int[] groupInDegree = new int[totalGroups];
        List<Integer>[] itemGraph = new List[n];
        List<Integer>[] groupGraph = new List[totalGroups];

        Arrays.setAll(groupItems, k -> new ArrayList<>());
        Arrays.setAll(itemGraph, k -> new ArrayList<>());
        Arrays.setAll(groupGraph, k -> new ArrayList<>());

        int nextGroupId = m;
        for (int item = 0; item < n; item++) {
            if (group[item] == -1) {
                group[item] = nextGroupId++;
            }
            groupItems[group[item]].add(item);
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                int prevGroup = group[prev];
                if (currGroup == prevGroup) {
                    itemInDegree[curr]++;
                    itemGraph[prev].add(curr);
                } else {
                    groupInDegree[currGroup]++;
                    groupGraph[prevGroup].add(currGroup);
                }
            }
        }

        List<Integer> allGroups = IntStream.range(0, totalGroups).boxed().toList();
        List<Integer> groupOrder = topoSort(groupInDegree, groupGraph, allGroups);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        int[] result = new int[n];
        int idx = 0;
        for (int groupId : groupOrder) {
            List<Integer> itemsInGroup = groupItems[groupId];
            if (itemsInGroup.isEmpty()) {
                continue;
            }
            List<Integer> itemOrder = topoSort(itemInDegree, itemGraph, itemsInGroup);
            if (itemOrder.size() != itemsInGroup.size()) {
                return new int[0];
            }
            for (int item : itemOrder) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(int[] inDegree, List<Integer>[] graph, List<Integer> nodes) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int node : nodes) {
            if (inDegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> sorted = new ArrayList<>(nodes.size());
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            sorted.add(curr);
            for (int next : graph[curr]) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return sorted.size() == nodes.size() ? sorted : List.of();
    }
}