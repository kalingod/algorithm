package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * 从root到子叶的路径和，等于target
 */
public class HasPathSum {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root==null) return false;
        targetSum -= root.val;
        if (root.left==null && root.right==null){
            return targetSum ==0;
        }

        if (root.left!=null){
            boolean leftHas = hasPathSum(root.left, targetSum);
            if (leftHas) return true;
        }

        if (root.right!=null){
            boolean rightHas = hasPathSum(root.right,targetSum);
            if (rightHas) return true;
        }
        return false;
    }
}
