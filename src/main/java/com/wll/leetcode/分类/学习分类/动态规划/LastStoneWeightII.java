package com.wll.leetcode.分类.学习分类.动态规划;

/**
 * @author wuyuele
 * @date 2025/7/14 03:15
 * @description
 *
 *
 */
public class LastStoneWeightII {
    public int lastStoneWeightII(int[] stones) {
        if (stones == null || stones.length == 0) return 0;
        int sum = 0;
        for (int n : stones) {
            sum += n;
        }
        int cap = sum / 2;
        int[] dp = new int[cap + 1];
        for (int i = 0; i < stones.length; i++) {
            for (int j = cap; j >= stones[i]; j--) {
                dp[j] = Math.max(dp[j], dp[j - stones[i]] + stones[i]);
            }
        }
        return sum - 2 * dp[cap];
    }

}
