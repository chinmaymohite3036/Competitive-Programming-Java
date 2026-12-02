class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // 1. Unite indices that can be swapped directly or transitively
        for (int i = 0, m = pairs.size(); i < m; i++) {
            List<Integer> pair = pairs.get(i);
            union(parent, size, pair.get(0), pair.get(1));
        }

        // 2. Count character frequencies per connected component root
        int[][] counts = new int[n][26];
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            parent[i] = root; // Flatten for O(1) lookup below
            counts[root][s.charAt(i) - 'a']++;
        }

        // 3. Greedily assign the smallest remaining character in each component
        char[] res = new char[n];
        int[] ptr = new int[n]; // Tracks smallest non-zero char index per root
        for (int i = 0; i < n; i++) {
            int root = parent[i];
            int[] freq = counts[root];
            int c = ptr[root];
            while (freq[c] == 0) {
                c++;
            }
            ptr[root] = c;
            freq[c]--;
            res[i] = (char) ('a' + c);
        }

        return new String(res);
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] size, int a, int b) {
        int ra = find(parent, a);
        int rb = find(parent, b);
        if (ra == rb) return;

        if (size[ra] < size[rb]) {
            parent[ra] = rb;
            size[rb] += size[ra];
        } else {
            parent[rb] = ra;
            size[ra] += size[rb];
        }
    }
}