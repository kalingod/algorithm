package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * 二叉树转为为二叉累加树
 */
public class ConvertBST {
    private int preValue = 0;
    public TreeNode convertBST(TreeNode root) {
        traversal(root);
        return root;
    }
    private void traversal(TreeNode root){
        if (root==null) return;
        traversal(root.right);
        root.val+=preValue;
        preValue =  root.val;
        traversal(root.left);
    }
}
