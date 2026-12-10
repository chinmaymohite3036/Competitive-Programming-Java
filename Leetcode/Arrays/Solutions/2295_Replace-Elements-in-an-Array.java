class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[1_000_001];
        for (int i = 0; i < nums.length; i++) {
            pos[nums[i]] = i;
        }

        for (int i = 0; i < operations.length; i++) {
            int oldVal = operations[i][0];
            int newVal = operations[i][1];
            int idx = pos[oldVal];

            nums[idx] = newVal;
            pos[newVal] = idx;
        }

        return nums;
    }
}