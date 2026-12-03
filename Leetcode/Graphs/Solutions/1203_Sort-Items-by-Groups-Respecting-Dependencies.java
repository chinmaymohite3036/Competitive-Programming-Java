class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        int edgeCount = 0;
        for (int i = 0; i < n; i++) {
            edgeCount += beforeItems.get(i).size();
        }

        int[] itemHead = new int[n];
        int[] itemTo = new int[edgeCount];
        int[] itemNext = new int[edgeCount];
        int[] itemIndegree = new int[n];
        Arrays.fill(itemHead, -1);

        int[] groupHead = new int[totalGroups];
        int[] groupTo = new int[edgeCount];
        int[] groupNext = new int[edgeCount];
        int[] groupIndegree = new int[totalGroups];
        Arrays.fill(groupHead, -1);

        int itemEdgeIdx = 0;
        int groupEdgeIdx = 0;

        for (int curr = 0; curr < n; curr++) {
            List<Integer> preds = beforeItems.get(curr);
            int gCurr = group[curr];
            for (int j = 0, sz = preds.size(); j < sz; j++) {
                int prev = preds.get(j);

                itemTo[itemEdgeIdx] = curr;
                itemNext[itemEdgeIdx] = itemHead[prev];
                itemHead[prev] = itemEdgeIdx++;
                itemIndegree[curr]++;

                int gPrev = group[prev];
                if (gPrev != gCurr) {
                    groupTo[groupEdgeIdx] = gCurr;
                    groupNext[groupEdgeIdx] = groupHead[gPrev];
                    groupHead[gPrev] = groupEdgeIdx++;
                    groupIndegree[gCurr]++;
                }
            }
        }

        int[] sortedGroups = topoSort(totalGroups, groupHead, groupTo, groupNext, groupIndegree);
        if (sortedGroups.length == 0) {
            return new int[0];
        }

        int[] sortedItems = topoSort(n, itemHead, itemTo, itemNext, itemIndegree);
        if (sortedItems.length == 0) {
            return new int[0];
        }

        int[] bucketHead = new int[totalGroups];
        int[] bucketNext = new int[n];
        Arrays.fill(bucketHead, -1);

        for (int i = n - 1; i >= 0; i--) {
            int item = sortedItems[i];
            int g = group[item];
            bucketNext[item] = bucketHead[g];
            bucketHead[g] = item;
        }

        int[] result = new int[n];
        int idx = 0;
        for (int i = 0; i < totalGroups; i++) {
            int g = sortedGroups[i];
            for (int item = bucketHead[g]; item != -1; item = bucketNext[item]) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private int[] topoSort(int nodes, int[] head, int[] to, int[] next, int[] indegree) {
        int[] order = new int[nodes];
        int front = 0, back = 0;

        for (int i = 0; i < nodes; i++) {
            if (indegree[i] == 0) {
                order[back++] = i;
            }
        }

        while (front < back) {
            int u = order[front++];
            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                if (--indegree[v] == 0) {
                    order[back++] = v;
                }
            }
        }

        return back == nodes ? order : new int[0];
    }
}