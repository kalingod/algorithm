package com.wll.leetcode.分类.学习分类.动态规划;

/**
 * @author wuyuele
 * @date 2025/7/14 15:48
 * @description
 */
public class FindTargetSumWays {

    public int findTargetSumWays(int[] nums, int target) {
        if (nums == null || nums.length == 0) return target == 0 ? 1 : 0;
        int sum = 0;
        for (int n : nums) {
            sum += n;
        }
        if (Math.abs(target)>sum) return 0;
        if ((target + sum) % 2 == 1) return 0;
        int cap = (target + sum) / 2;
        int[] dp = new int[cap + 1];
        // 容量为0且没有物品时，有一种组合方案
        dp[0] = 1;
        for (int i = 0; i < nums.length; i++) {
            for (int j = cap; j >= nums[i]; j--) {
                dp[j] += dp[j - nums[i]];
            }
        }
        return dp[cap];
    }

}
