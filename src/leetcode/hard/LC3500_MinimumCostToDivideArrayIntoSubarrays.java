package leetcode.hard;

public class LC3500_MinimumCostToDivideArrayIntoSubarrays {
    public static void main(String[] args) {
        LC3500_MinimumCostToDivideArrayIntoSubarrays lc = new LC3500_MinimumCostToDivideArrayIntoSubarrays();

        int[] nums = new int[]{3, 1, 4};
        int[] cost = new int[]{4, 6, 6};
        int k = 1;

        System.out.println(lc.minimumCost(nums, cost, k));
    }

//  Time Complexity - O(n^2)
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long totalCost = prefixCost[n];
        long INF = Long.MAX_VALUE / 4;

        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            dp[i] = INF;

            for (int j = 0; j < i; j++) {
                long segmentCost =
                        (prefixNums[i] + k) * (prefixCost[i] - prefixCost[j]);

                long boundaryCost = 0;

                if (j > 0) {
                    boundaryCost = (long) k * (totalCost - prefixCost[j]);
                }

                dp[i] = Math.min(dp[i], dp[j] + segmentCost + boundaryCost);
            }
        }

        return dp[n];
    }
}
