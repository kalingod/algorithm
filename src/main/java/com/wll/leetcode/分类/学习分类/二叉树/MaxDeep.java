package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * @author wuyuele
 * @date 2025/6/26 15:28
 * @description 求二叉树的最大深度，最大深度就高度，这是二叉树高度的定义 根节点的高度 == 二叉树的高度 == 二叉树的最大深度
 *
 * 思路：左右中的方式，后序遍历，先求左子树和右子树的最大高度，然后二者取大即可，取大后+1即是当前树的最大高度
 */
public class MaxDeep {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return Integer.max(left, right) + 1;
    }

}
