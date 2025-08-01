package com.wll.leetcode.分类.学习分类.动态规划;

import java.util.Arrays;

/**
 * @author wuyuele
 * @date 2025/7/15 20:22
 * @description
 * 给你一个整数数组 coins ，表示不同面额的硬币；以及一个整数 amount ，表示总金额。
 *
 * 计算并返回可以凑成总金额所需的 最少的硬币个数 。如果没有任何一种硬币组合能组成总金额，返回 -1 。
 *
 * 你可以认为每种硬币的数量是无限的。
 *
 */
public class CoinChange {

    public static void main(String[] args) {

    }

    public int coinChange(int[] coins, int amount) {
        if (coins == null || coins.length == 0) return 0;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE-1);
        dp[0] = 0;
        for (int n : coins) {
            for (int j = n; j <= amount; j++) {
                dp[j] = Math.min(dp[j], dp[j - n] + 1);
            }
        }
        return dp[amount] == Integer.MAX_VALUE-1 ? -1 : dp[amount];
    }
}
