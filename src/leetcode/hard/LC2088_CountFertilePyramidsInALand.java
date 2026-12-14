package leetcode.hard;

public class LC2088_CountFertilePyramidsInALand {
    public static void main(String[] args) {
        LC2088_CountFertilePyramidsInALand lc = new LC2088_CountFertilePyramidsInALand();

        int[][] grid = new int[][]{{1, 1, 1}, {1, 1, 1}};

        System.out.println(lc.countPyramids(grid));
    }

//  Time Complexity - O(m x n)
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        int[][] dp = new int[m][n];

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = 1;
                    if (i + 1 < m && j > 0 && j + 1 < n) {
                        dp[i][j] += Math.min(dp[i + 1][j - 1], Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                    }
                    count += dp[i][j] - 1;
                }
            }
        }

        dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = 1;
                    if (i > 0 && j > 0 && j + 1 < n) {
                        dp[i][j] += Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i - 1][j + 1]));
                    }
                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}
