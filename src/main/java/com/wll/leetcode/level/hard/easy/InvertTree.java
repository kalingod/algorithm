package com.wll.leetcode.level.hard.easy;

import com.wll.leetcode.common.TreeNode;

public class InvertTree {
    public TreeNode invertTree(TreeNode root) {
        if (root == null){
            return null;
        }
        TreeNode rightroot = invertTree(root.right);
        TreeNode leftroot =  invertTree(root.left);
        root.right = leftroot;
        root.left = rightroot;
        return root;
    }

    public void swap(TreeNode rightNode,TreeNode leftNode){
        TreeNode temp = rightNode.right;
        rightNode.right = leftNode.left;
        leftNode.left = temp;
    }
}
