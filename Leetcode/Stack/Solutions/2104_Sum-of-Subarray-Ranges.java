class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] stack = new int[n];
        long sumMin = 0;
        long sumMax = 0;

        int top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || nums[stack[top]] >= nums[i])) {
                int mid = stack[top--];
                int left = (top >= 0) ? stack[top] : -1;
                sumMin += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack[++top] = i;
        }

        top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || nums[stack[top]] <= nums[i])) {
                int mid = stack[top--];
                int left = (top >= 0) ? stack[top] : -1;
                sumMax += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack[++top] = i;
        }

        return sumMax - sumMin;
    }
}