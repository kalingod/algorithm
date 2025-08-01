package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * @author wuyuele
 * @date 2025/6/26 18:36
 * @description 给你二叉树的根节点 root 和一个表示目标和的整数 targetSum 。判断该树中是否存在 根节点到叶子节点 的路径，这条路径上所有节点值相加等于目标和 targetSum 。如果存在，返回 true ；否则，返回 false 。
 * <p>
 * 叶子节点 是指没有子节点的节点。
 *
 *
 * 思路：递归遍历，每次遍历一个节点-root.val，然后到子叶节点时判断子叶节点的值和target是否相同，也即是在遍历路径上已经对数值进行了操作
 */
public class HasPathSum {
//    public boolean hasPathSum(TreeNode root, int targetSum) {
//        if (root == null) return false;
//        if (root.left == null && root.right == null) {
//            return root.val == targetSum;
//        }
//        int newTarget = targetSum-root.val;
//        return hasPathSum(root.left, newTarget) || hasPathSum(root.right, newTarget);
//    }


    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root==null) return false;
        if (root.left==null&& root.right==null){

            return root.val ==targetSum;
        }
        int newValue = targetSum-root.val;
        return hasPathSum(root.left,newValue)||hasPathSum(root.right,newValue);
    }

}
