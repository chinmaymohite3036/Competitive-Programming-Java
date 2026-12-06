class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;

        int[] raw = new int[2 * m];
        for (int i = 0; i < m; i++) {
            raw[2 * i] = pairs[i][0];
            raw[2 * i + 1] = pairs[i][1];
        }
        Arrays.sort(raw);

        int vCount = 0;
        for (int i = 0; i < raw.length; i++) {
            if (i == 0 || raw[i] != raw[i - 1]) {
                raw[vCount++] = raw[i];
            }
        }

        int[] head = new int[vCount];
        Arrays.fill(head, -1);
        int[] to = new int[m];
        int[] next = new int[m];
        int[] outDeg = new int[vCount];
        int[] inDeg = new int[vCount];

        int defaultStart = 0;
        for (int i = 0; i < m; i++) {
            int u = Arrays.binarySearch(raw, 0, vCount, pairs[i][0]);
            int v = Arrays.binarySearch(raw, 0, vCount, pairs[i][1]);
            if (i == 0) defaultStart = u;

            to[i] = v;
            next[i] = head[u];
            head[u] = i;

            outDeg[u]++;
            inDeg[v]++;
        }

        int startNode = defaultStart;
        for (int u = 0; u < vCount; u++) {
            if (outDeg[u] - inDeg[u] == 1) {
                startNode = u;
                break;
            }
        }

        int[] stack = new int[m + 1];
        int[] path = new int[m + 1];
        int top = 0;
        int pathIdx = 0;

        stack[top++] = startNode;
        while (top > 0) {
            int u = stack[top - 1];
            int edge = head[u];
            if (edge != -1) {
                head[u] = next[edge]; 
                stack[top++] = to[edge];
            } else {
                path[pathIdx++] = u;
                top--;
            }
        }

        int[][] result = new int[m][2];
        for (int i = 0; i < m; i++) {
            result[i][0] = raw[path[m - i]];
            result[i][1] = raw[path[m - 1 - i]];
        }

        return result;
    }
}