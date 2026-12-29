import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] < 0) continue; // unreachable set

            int position = Integer.bitCount(mask) + 1;
            for (int rest = full ^ mask; rest != 0; rest &= rest - 1) {
                int i = Integer.numberOfTrailingZeros(rest);
                if ((mask & pre[i]) != pre[i]) continue;

                int next = mask | (1 << i);
                dp[next] = Math.max(dp[next], dp[mask] + score[i] * position);
            }
        }
        return dp[full];
    }
}