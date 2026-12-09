boolean[][] canReplace = new boolean[128][128];
        for (int c = 0; c < 128; c++) {
            canReplace[c][c] = true;
        }
        for (int i = 0; i < mappings.length; i++) {
            canReplace[mappings[i][0]][mappings[i][1]] = true;
        }

        char[] sArr = s.toCharArray();
        char[] subArr = sub.toCharArray();
        int n = sArr.length;
        int m = subArr.length;

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && canReplace[subArr[j]][sArr[i + j]]) {
                j++;
            }
            if (j == m) {
                return true;
            }
        }

        return false;