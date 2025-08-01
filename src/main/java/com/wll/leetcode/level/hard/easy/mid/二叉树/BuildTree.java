package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.Arrays;

/**
 * 构造二叉树：给中序数组 + 后续数组
 * <p>
 * 后续知道跟节点，然后在中序中找该节点，就可以分割出中序列的 左右子数组
 * 然后根据中序的左子数组又可以分割后续的左子数组
 */
public class BuildTree {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (postorder == null || postorder.length == 0) return null;
        int rootValue = postorder[postorder.length - 1];
        TreeNode root = new TreeNode(rootValue);
        if (postorder.length == 1) return root;
        int indexInorder = 0;
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == rootValue) {
                indexInorder = i;
                break;
            }
        }
        int[] leftInorder = splitArray(inorder, 0, indexInorder - 1);
        int[] rightInorder = splitArray(inorder, indexInorder + 1, inorder.length - 1);

        // 分割后序遍历数组，使用中序数组中根节点的下标
        int[] leftPostorder = splitArray(postorder, 0, indexInorder - 1);
        int[] rightPostorder = splitArray(postorder, indexInorder, postorder.length - 2);


        root.left = buildTree(leftInorder, leftPostorder);
        root.right = buildTree(rightInorder, rightPostorder);
        return root;
    }


    public TreeNode buildTree1(int[] inorder, int[] postorder) {
        if (postorder == null || postorder.length == 0) return null;
        int rootValue = postorder[postorder.length - 1];
        TreeNode root = new TreeNode(rootValue);
        if (postorder.length == 1) return root;
        int indexInorder = 0;
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == rootValue) {
                indexInorder = i;
                break;
            }
        }

        int[] leftInorder  = splitArray(inorder, 0, indexInorder - 1);
        int[] rightInorder = splitArray(inorder, indexInorder + 1, inorder.length - 1);

        // 修正后序遍历数组的分割逻辑
        int[] leftPostorder = splitArray(postorder, 0, leftInorder.length - 1);
        int[] rightPostorder = splitArray(postorder, leftInorder.length, postorder.length - 2);

        TreeNode left = buildTree(leftInorder, leftPostorder);
        TreeNode right = buildTree(rightInorder, rightPostorder);
        root.left = left;
        root.right = right;
        return root;
    }

    private static int[] splitArray(int[] array, int start, int end) {
        int size = end - start + 1;
        int[] result = new int[size];
        for (int i = start; i <= end; i++) {
            result[i - start] = array[i];
        }
        return result;
    }

}
