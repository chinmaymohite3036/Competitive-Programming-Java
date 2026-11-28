class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];
        for (int i = 0; i < n; i++) {
            freq[items[i][0]]++;
        }

        int[] divCount = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) continue;
            for (int m = f; m <= n; m += f) {
                divCount[f] += freq[m];
            }
        }

        long[] packed = new long[n];
        for (int i = 0; i < n; i++) {
            long price = items[i][1];
            long freeCap = divCount[items[i][0]] - 1;
            packed[i] = (price << 32) | (freeCap & 0xFFFFFFFFL);
        }
        Arrays.sort(packed);

        long rem = budget;
        long minPrice = packed[0] >>> 32;
        long totalItems = 0;

        for (int i = 0; i < n && rem > 0; i++) {
            long price = packed[i] >>> 32;
            long cap = packed[i] & 0xFFFFFFFFL;
            if (cap == 0) continue;

            if (price >= 2 * minPrice) break;

            long canBuy = Math.min(cap, rem / price);
            if (canBuy > 0) {
                totalItems += canBuy * 2;
                rem -= canBuy * price;
            }
        }

        totalItems += rem / minPrice;

        return totalItems;
    }
}