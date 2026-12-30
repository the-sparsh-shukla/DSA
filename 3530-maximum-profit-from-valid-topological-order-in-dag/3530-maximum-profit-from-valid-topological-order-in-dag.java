class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }
        int N = 1 << n;
        int[] dp = new int[N];
        for (int i = 0; i < N; i++) {
            dp[i] = -1;
        }
        dp[0] = 0;
        for (int mask = 0; mask < N; mask++) {
            int cur = dp[mask];
            if (cur < 0) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                int bit = 1 << i;
                if ((mask & bit) != 0) {
                    continue;
                }
                if ((pre[i] & ~mask) != 0) {
                    continue;
                }
                int nmask = mask | bit;
                int val = cur + score[i] * pos;
                if (val > dp[nmask]) {
                    dp[nmask] = val;
                }
            }
        }
        return dp[N - 1];
    }
}
