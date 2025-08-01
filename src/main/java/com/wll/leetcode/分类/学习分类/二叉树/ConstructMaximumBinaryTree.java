package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * @author wuyuele
 * @date 2025/6/27 17:11
 * @description 给定一个不重复的整数数组 nums 。 最大二叉树 可以用下面的算法从 nums 递归地构建:
 * <p>
 * 创建一个根节点，其值为 nums 中的最大值。
 * 递归地在最大值 左边 的 子数组前缀上 构建左子树。
 * 递归地在最大值 右边 的 子数组后缀上 构建右子树。
 * 返回 nums 构建的 最大二叉树 。
 */
public class ConstructMaximumBinaryTree {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        if (nums.length == 0) {
            return null;
        }
        if (nums.length == 1) {
            return new TreeNode(nums[0]);
        }
        int[] max = findMax(nums);
        int value = max[0];
        int index = max[1];

        int[] leftNums = new int[index];
        int[] rightNums = new int[nums.length - index - 1];

        for (int i = 0; i < leftNums.length; i++) {
            leftNums[i] = nums[i];
        }

        for (int i = index + 1; i < nums.length; i++) {
            rightNums[i - index - 1] = nums[i];
        }

        TreeNode leftNode = constructMaximumBinaryTree(leftNums);
        TreeNode rightNode = constructMaximumBinaryTree(rightNums);
        TreeNode root = new TreeNode(value);
        root.left = leftNode;
        root.right = rightNode;
        return root;
    }


    /**
     * result[0] = value
     * result[1] = index
     *
     * @param nums
     * @return
     */
    public int[] findMax(int[] nums) {
        int max = nums[0];
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
                index = i;
            }
        }
        return new int[]{max, index};
    }
}
