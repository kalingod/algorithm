package com.wll.leetcode.分类.学习分类.动态规划;

/**
 * @author wuyuele
 * @date 2025/7/9 21:28
 * @description 斐波那契额数列的 广义dp求解方法
 */
public class Fib {
    public int fib(int n) {
        if (n == 0 ) return 0;
        if (n == 1) return 1;
        int[] dp = new int[n];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i < n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n - 1];
    }

}
