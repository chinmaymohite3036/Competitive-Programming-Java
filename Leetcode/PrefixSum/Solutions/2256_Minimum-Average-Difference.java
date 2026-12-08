int n = nums.length;
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIdx = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long leftAvg = prefixSum / (i + 1);
            int rightCount = n - i - 1;
            long rightAvg = rightCount == 0 ? 0 : (totalSum - prefixSum) / rightCount;

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                bestIdx = i;
                if (minDiff == 0) return bestIdx; // Early exit on optimal 0
            }
        }

        return bestIdx;