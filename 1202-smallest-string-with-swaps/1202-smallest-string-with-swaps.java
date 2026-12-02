
class DSU {
    int[] parent;
    int[] rank;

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

    void union(int x, int y) {

        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        }
        else if (rank[py] < rank[px]) {
            parent[py] = px;
        }
        else {
            parent[py] = px;
            rank[px]++;
        }
    }
}


class Solution {

    public String smallestStringWithSwaps(
        String s,
        List<List<Integer>> pairs
    ) {

        int n = s.length();

        DSU dsu = new DSU(n);

        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            dsu.union(u, v);
        }

        Map<Integer, List<Character>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = dsu.find(i);

            if (!groups.containsKey(root)) {
                groups.put(root, new ArrayList<>());
            }

            groups.get(root).add(s.charAt(i));
        }

        for (List<Character> list : groups.values()) {
            Collections.sort(list);
        }

        Map<Integer, Integer> index = new HashMap<>();

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = dsu.find(i);

            int pos = index.getOrDefault(root, 0);

            ans.append(groups.get(root).get(pos));

            index.put(root, pos + 1);
        }

        return ans.toString();
    }
}

