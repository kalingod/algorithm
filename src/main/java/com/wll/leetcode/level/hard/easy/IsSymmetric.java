package com.wll.leetcode.level.hard.easy;

import com.wll.leetcode.common.TreeNode;

/**
 * 对称二叉树
 * <p>
 * 描述：给定的一颗二叉树是否是对称的
 * <p>
 * 思路：若一颗二叉树对称，那么左子树的左子树和右子树是对称的，左子树的左子树和右子树的右子树以及左子树的右子树和右子树的左子树都是对称的
 * 对于没有左右子树的节点，节点的值是相同的
 */
public class IsSymmetric {
    public boolean isSymmetric(TreeNode root) {
        if (root==null) return true;
        return helper(root.left,root.right);
    }
    public boolean helper(TreeNode left, TreeNode right) {
        if (left == null && right == null) {
            return true;
        }
        if (left == null) {
            return false;
        }
        if (right == null) {
            return false;
        }
        return  (right.val == left.val) &&
                helper(left.left,right.right)
                && helper(left.right,right.left);

    }

    public static void main(String[] args) {
        System.out.println(null==null);
    }


}
