package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * @author wuyuele
 * @date 2025/6/30 15:59
 * @description TODO: 简要说明该类的作用
 */
public class MergeTrees {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null) return root2;
        if (root2 == null) return root1;
        TreeNode root = new TreeNode(root1.val + root2.val);

        TreeNode left = mergeTrees(root1.left, root2.left);
        TreeNode right = mergeTrees(root1.right, root2.right);
        root.left = left;
        root.right = right;
        return root;
    }
}
