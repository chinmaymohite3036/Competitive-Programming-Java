class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();

        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && tArr[j] != sArr[i]) {
                j++;
            }
            pref[i] = j;
            if (j < m) {
                j++;
            }
        }

        if (pref[n - 1] < m) {
            return true;
        }

        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && tArr[j] != sArr[i]) {
                j--;
            }
            suff[i] = j;
            if (j >= 0) {
                j--;
            }
        }

        for (int i = 0; i < n; i++) {
            int leftEnd = (i == 0) ? -1 : pref[i - 1];
            int rightStart = (i == n - 1) ? m : suff[i + 1];
            if (leftEnd < m && rightStart >= 0 && leftEnd + 1 < rightStart) {
                return true;
            }
        }

        return false;
    }
}
