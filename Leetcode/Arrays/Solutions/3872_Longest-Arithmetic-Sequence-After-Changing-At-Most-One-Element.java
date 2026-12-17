class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            if (left[i] > ans) {
                ans = left[i];
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i > 0 && left[i - 1] + 1 > ans) {
                ans = left[i - 1] + 1;
            }
            if (i < n - 1 && right[i + 1] + 1 > ans) {
                ans = right[i + 1] + 1;
            }
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if ((gap & 1) == 0) {
                    int d = gap / 2;
                    int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                    int rightLen = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                    int merged = leftLen + 1 + rightLen;
                    if (merged > ans) {
                        ans = merged;
                    }
                }
            }
        }

        return ans;
    }
}