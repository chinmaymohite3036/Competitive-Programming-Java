class Solution {
    private static final int OFFSET = 1000;
    private char[] c1, c2;
    private int n1, n2;
    private boolean[][][] visited;

    public boolean possiblyEquals(String s1, String s2) {
        c1 = s1.toCharArray();
        c2 = s2.toCharArray();
        n1 = c1.length;
        n2 = c2.length;
        visited = new boolean[n1 + 1][n2 + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        if (visited[i][j][diff + OFFSET]) {
            return false;
        }
        visited[i][j][diff + OFFSET] = true;

        if (i < n1 && Character.isDigit(c1[i])) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(c1[k]); k++) {
                val = val * 10 + (c1[k] - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return true;
                }
            }
            return false;
        }

        if (j < n2 && Character.isDigit(c2[j])) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(c2[k]); k++) {
                val = val * 10 + (c2[k] - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return true;
                }
            }
            return false;
        }

        if (diff > 0) {
            return j < n2 && dfs(i, j + 1, diff - 1);
        }
        if (diff < 0) {
            return i < n1 && dfs(i + 1, j, diff + 1);
        }

        return i < n1 && j < n2 && c1[i] == c2[j] && dfs(i + 1, j + 1, 0);
    }
}