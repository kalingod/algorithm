package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * @author wuyuele
 * @date 2025/6/26 17:11
 * @description 判断是否是平衡二叉树
 * <p>
 * 思路：递归遍历左右子树，求高度然后计算差值是否大于1
 */
public class IsBalanced {
    public boolean isBalanced(TreeNode root) {
        return getHeight(root) != -1;
    }


    public int getHeight(TreeNode root) {
        if (root == null) return 0;
        int left = getHeight(root.left);
        if (left == -1) {
            return -1;
        }
        int right = getHeight(root.right);
        if (right == -1) {
            return -1;
        }
        if (Math.abs(left - right) > 1) {
            return -1;
        }
        return Math.max(left, right) + 1;
    }
}
