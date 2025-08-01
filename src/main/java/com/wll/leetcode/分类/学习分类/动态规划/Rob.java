package com.wll.leetcode.分类.学习分类.动态规划;

import com.wll.leetcode.common.TreeNode;

/**
 * @author wuyuele
 * @date 2025/7/24 16:02
 * @description 你是一个专业的小偷，计划偷窃沿街的房屋。每间房内都藏有一定的现金，影响你偷窃的唯一制约因素就是相邻的房屋装有相互连通的防盗系统，如果两间相邻的房屋在同一晚上被小偷闯入，系统会自动报警。
 * <p>
 * 给定一个代表每个房屋存放金额的非负整数数组，计算你 不触动警报装置的情况下 ，一夜之内能够偷窃到的最高金额。
 */
public class Rob {
    public int rob1(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];
        // dp[i]下标为i的房子偷不偷
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 2] + nums[i], dp[i - 1]);
        }
        return dp[nums.length - 1];
    }

    public int rob2(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];
        int[] nums1 = new int[nums.length - 1];

        System.arraycopy(nums, 1, nums1, 0, nums.length - 1);
        int[] nums2 = new int[nums.length - 1];
        System.arraycopy(nums, 0, nums2, 0, nums.length - 1);
        return Math.max(rob1(nums1), rob1(nums2));
    }


    public int rob(TreeNode root) {
        int[] result = dfsRob(root);
        return Math.max(result[0], result[1]);
    }

    public int[] dfsRob(TreeNode root) {
        if (root == null) return new int[2];
        int[] l = dfsRob(root.left);
        int[] r = dfsRob(root.right);
        // [0] 不偷
        int robValue = root.val + l[0] +r[0];
        int notRobValue = Math.max(l[0],l[1])+ Math.max(r[0],r[1]);
        return new int[]{notRobValue,robValue};
    }

}
