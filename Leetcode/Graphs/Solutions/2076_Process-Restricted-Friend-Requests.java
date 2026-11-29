class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int m = requests.length;
        boolean[] result = new boolean[m];

        for (int j = 0; j < m; j++) {
            int rootU = find(parent, requests[j][0]);
            int rootV = find(parent, requests[j][1]);

            if (rootU == rootV) {
                result[j] = true;
                continue;
            }

            boolean valid = true;
            for (int i = 0; i < restrictions.length; i++) {
                int rx = find(parent, restrictions[i][0]);
                int ry = find(parent, restrictions[i][1]);

                if ((rx == rootU && ry == rootV) || (rx == rootV && ry == rootU)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(parent, size, rootU, rootV);
                result[j] = true;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; 
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] size, int a, int b) {
        if (size[a] < size[b]) {
            parent[a] = b;
            size[b] += size[a];
        } else {
            parent[b] = a;
            size[a] += size[b];
        }
    }
}