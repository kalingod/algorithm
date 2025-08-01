package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * @author wuyuele
 * @date 2025/6/26 18:06
 * @description 给定二叉树的根节点 root ，返回所有左叶子之和。
 */
public class SumOfLeftLeaves {
    public int sumOfLeftLeaves(TreeNode root) {
        if (root == null) return 0;
        int sum = 0;
        if (root.left != null && isLeaf(root.left)) {
            sum += root.left.val;
        }
        int left = sumOfLeftLeaves(root.left);
        int right = sumOfLeftLeaves(root.right);
        return sum + left + right;
    }

    public boolean isLeaf(TreeNode root) {
        return root.left == null && root.right == null;
    }
}
