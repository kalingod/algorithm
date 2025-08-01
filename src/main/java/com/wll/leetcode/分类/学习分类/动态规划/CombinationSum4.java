package com.wll.leetcode.分类.学习分类.动态规划;

import java.util.Arrays;

/**
 * @author wuyuele
 * @date 2025/7/15 20:03
 * @description 给你一个由 不同 整数组成的数组 nums ，和一个目标整数 target 。请你从 nums 中找出并返回总和为 target 的元素组合的个数。
 * <p>
 * 题目数据保证答案符合 32 位整数范围。
 */
public class CombinationSum4 {

    public static void main(String[] args) {
        combinationSum4(new int[]{1, 2, 3}, 4);

    }

    public static int combinationSum4(int[] nums, int target) {
        if (nums == null || nums.length == 0) return 0;
        int[] dp = new int[target + 1];
        // 认为到0有1种办法
        dp[0] = 1;
        for (int i = 0; i <= target; i++) {
            for (int n : nums) {
                if (i < n) continue;
                dp[i] += dp[i - n];
            }
        }
        return dp[target];
    }

}
