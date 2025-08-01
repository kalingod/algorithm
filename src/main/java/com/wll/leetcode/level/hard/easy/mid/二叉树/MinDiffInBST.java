package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * 二叉搜索树的不同节点直接的最小绝对差
 *
 * 思路：二叉搜索树的中序遍历一定是有序的，所以等价于一个有序数组的任意连个元素差的最小值，显然这个值一定是某两个相邻的元素的结果
 * 很容易想到，如果不是相邻的两个值，差值肯定大于中间夹着的数值，所以中序遍历，配合辅助的及节点，计算两两之间的差值取最小值即得到结果
 */
public class MinDiffInBST {

    private int minSubValue = Integer.MAX_VALUE;

    private TreeNode pre=  null;
    public int minDiffInBST(TreeNode root) {
        traversal(root);
        return minSubValue;
    }

    private void traversal(TreeNode root){
        if (root==null) return;
        minDiffInBST(root.left);

        if (pre!=null && root.val-pre.val<minSubValue){
            minSubValue = root.val-pre.val;
        }
        pre = root;
        minDiffInBST(root.right);
    }
}
