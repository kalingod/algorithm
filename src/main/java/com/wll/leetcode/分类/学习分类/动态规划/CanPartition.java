package com.wll.leetcode.分类.学习分类.动态规划;

import java.util.Arrays;

/**
 * @author wuyuele
 * @date 2025/7/11 23:02
 * @description
 */
public class CanPartition {
    public boolean canPartition1(int[] nums) {
        if (nums == null || nums.length == 0) return true;
        int sum = 0;
        for (int n : nums) {
            sum += n;
        }
        if (sum % 2 == 1) {
            return false;
        }
        int target = sum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int n : nums) {
            for (int j = target; j >= n; j--) {
                dp[j] = dp[j] || dp[j - n];
            }
            if (dp[target]) return true;
        }
        return dp[target];
    }

    public boolean canPartition(int[] nums) {
        if (nums == null || nums.length == 0) return true;

        int sum = 0;
        for (int n : nums) {
            sum += n;
        }
        if (sum % 2 == 1) return false;
        int target = sum / 2;
        int[] dp = new int[target + 1];

        for (int i = 0; i < nums.length; i++) {
            for (int j = target; j >= nums[i]; j--) {
                dp[j] = Math.max(dp[j], dp[j - nums[i]] + nums[i]);
            }
            if (dp[target] == target) return true;
        }
        return false;
    }
}
