import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] e : edges) {
            prereqMask[e[1]] |= (1 << e[0]);
        }

        int size = 1 << n;
        int[] dp = new int[size];
        Arrays.fill(dp, Integer.MIN_VALUE / 2);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            int pos = Integer.bitCount(mask) + 1;
            int current = dp[mask];
            if (current < 0) {
                continue;
            }
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 && (mask & prereqMask[u]) == prereqMask[u]) {
                    int nextMask = mask | (1 << u);
                    int cand = current + score[u] * pos;
                    if (cand > dp[nextMask]) {
                        dp[nextMask] = cand;
                    }
                }
            }
        }

        return dp[size - 1];
    }
}
