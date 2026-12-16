public class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i - 1] <= nums[i]) ? left[i - 1] + 1 : 1;
            if (left[i] > ans) {
                ans = left[i];
            }
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        for (int i = 0; i < n; i++) {
            if (i > 0 && left[i - 1] + 1 > ans) {
                ans = left[i - 1] + 1;
            }
            if (i < n - 1 && right[i + 1] + 1 > ans) {
                ans = right[i + 1] + 1;
            }
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                int merged = left[i - 1] + 1 + right[i + 1];
                if (merged > ans) {
                    ans = merged;
                }
            }
        }

        return ans;
    }
}