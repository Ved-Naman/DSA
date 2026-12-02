class Solution {
    private int[] parent;
    private int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> indexGroups = new HashMap<>();
        Map<Integer, List<Character>> charGroups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            indexGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
            charGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
        }

        char[] result = new char[n];
        for (int root : indexGroups.keySet()) {
            List<Integer> indices = indexGroups.get(root);
            List<Character> chars = charGroups.get(root);
            Collections.sort(indices);
            Collections.sort(chars);
            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return;
        }
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }
}