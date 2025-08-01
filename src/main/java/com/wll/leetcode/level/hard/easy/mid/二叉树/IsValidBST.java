package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * 判断一个二叉树是否是二叉搜索树
 * <p>
 * 思路：中序遍历的结果是一个升序数组即可，仿照有序有序数组的双指针比较
 */
public class IsValidBST {
    TreeNode preNode = null;
    public boolean isValidBST(TreeNode root) {
        if (root == null) return true;
        boolean left = isValidBST(root.left);
        if (preNode != null && preNode.val >= root.val) {
            return false;
        }
        preNode = root;
        boolean right = isValidBST(root.right);
        return left & right;
    }

//    private boolean helper(TreeNode root,TreeNode preNode){
//        if (root == null) return true;
//        boolean left = helper(root.left);
//        if (preNode != null && preNode.val > root.val) {
//            return false;
//        }
//        preNode = root;
//        boolean right = helper(root.right);
//        return left & right;
//
//    }

}
