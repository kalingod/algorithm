package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * @author wuyuele
 * @date 2025/6/27 16:23
 * @description 给定两个整数数组 inorder 和 postorder ，其中 inorder 是二叉树的中序遍历， postorder 是同一棵树的后序遍历，请你构造并返回这颗 二叉树 。
 */
public class BuildTree {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (postorder == null || postorder.length == 0) return null;
        int rootValue = postorder[postorder.length - 1];
        int index = 0;
        for (int j : inorder) {
            if (j == rootValue) {
                break;
            }
            index++;
        }
        int[] leftInorder = new int[index];
        int[] rightInorder = new int[inorder.length - index-1];
        for (int i = 0; i < index; i++) {
            leftInorder[i] = inorder[i];
        }
        for (int i = index + 1; i < inorder.length; i++) {
            rightInorder[i-index-1] = inorder[i];
        }
        int[] leftPostorder = new int[leftInorder.length];
        int[] rightPostorder = new int[rightInorder.length];
        for (int i = 0; i < leftPostorder.length; i++) {
            leftPostorder[i] = postorder[i];
        }

        for (int i = leftPostorder.length; i < postorder.length-1; i++) {
            rightPostorder[i-leftPostorder.length] = postorder[i];
        }
        TreeNode leftRoot = buildTree(leftInorder, leftPostorder);
        TreeNode rightRoot = buildTree(rightInorder, rightPostorder);
        TreeNode root = new TreeNode(rootValue);
        root.left = leftRoot;
        root.right = rightRoot;
        return root;
    }


    private int[][] splitInorder(int[] inorder, int rootValue) {
        int index = 0;
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[index] == rootValue) {
                break;
            }
            index++;
        }

        int[] leftInorder = new int[index];
        for (int i = 0; i < index; i++) {
            leftInorder[i] = inorder[i];
        }

        int[] rightInorder = new int[inorder.length - index];
        for (int i = index + 1; i < inorder.length; i++) {
            rightInorder[i] = inorder[i];
        }
        return new int[][]{leftInorder, rightInorder};

    }

}
