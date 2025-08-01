package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * 二叉树的左子叶节点的和
 */
public class SumOfLeftLeaves {
    public int sumOfLeftLeaves(TreeNode root) {

        if (root == null) return 0;
        if (root.left == null && root.right == null) return 0;

        int left = sumOfLeftLeaves(root.left);
        int right = sumOfLeftLeaves(root.right);

        // 只有左子叶会被加上，其他节点的midValue都是0，他们只有左右子树的值
        int midValue = 0;
        if (root.left != null && root.left.left == null && root.left.right == null) {
            midValue = root.left.val;
        }
        return midValue + left + right;
    }

}
