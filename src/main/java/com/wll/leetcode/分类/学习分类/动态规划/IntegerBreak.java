package com.wll.leetcode.分类.学习分类.动态规划;

/**
 * @author wuyuele
 * @date 2025/7/10 22:45
 * @description
 *
 * 给定一个正整数 n ，将其拆分为 k 个 正整数 的和（ k >= 2 ），并使这些整数的乘积最大化。
 *
 * 返回 你可以获得的最大乘积 。
 *
 */
public class IntegerBreak {
    public int integerBreak(int n) {
        if (n <= 1) return 0;
        if (n == 2) return 1;
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 0;
        dp[2] = 1;
        for (int i = 3; i <= n; i++) {
            int curMax = 0;
            for (int j = 1; j <= i/2; j++) {
                curMax = Math.max(Math.max(j * (i - j), j * dp[i - j]), curMax);
            }
            dp[i] = curMax;
        }
        return dp[n];
    }

}
