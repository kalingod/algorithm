package com.wll.leetcode.分类.学习分类.动态规划;

/**
 * @author wuyuele
 * @date 2025/7/10 17:29
 * @description
 */
public class UniquePathsWithObstacles {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if (obstacleGrid.length == 0) return 0;
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            if (obstacleGrid[i][0] == 1) {
                break;
            }
            dp[i][0] = 1;
        }

        for (int i = 0; i < n; i++) {
            if (obstacleGrid[0][i] == 1) {
                break;
            }
            dp[0][i] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }

    // 更加精简优秀的写法
    public int uniquePathsWithObstacles1(int[][] g) {
        if (g == null || g.length == 0 || g[0].length == 0) return 0;
        int m = g.length, n = g[0].length;
        int[][] dp = new int[m][n];

        // 起点被挡
        if (g[0][0] == 1) return 0;
        dp[0][0] = 1;

        // 首行 & 首列
        for (int i = 1; i < m; i++) dp[i][0] = (g[i][0] == 1) ? 0 : dp[i - 1][0];
        for (int j = 1; j < n; j++) dp[0][j] = (g[0][j] == 1) ? 0 : dp[0][j - 1];

        // 其余格子
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (g[i][j] == 0)
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }


}
