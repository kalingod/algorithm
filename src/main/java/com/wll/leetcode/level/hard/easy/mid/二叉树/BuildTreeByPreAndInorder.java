package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * 由中间序遍历和前序遍历结果构建二叉树
 * <p>
 * 核心思路，找出左子树遍历结果，右子树遍历结果，当前root，然后再递归的处理左右子树遍历的结果
 */
public class BuildTreeByPreAndInorder {

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || preorder.length == 0) {
            return null;
        }
        int rootValue = preorder[0];
        TreeNode root = new TreeNode(rootValue);
        int index = 0;
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == rootValue) {
                index = i;
                break;
            }
        }

        int[] leftInorder = splitArray(inorder,0,index-1);
        int[] rightInorder = splitArray(inorder,index+1,inorder.length-1);
        int[] leftPreorder = splitArray(preorder,1,leftInorder.length);
        int[] rightPreorder = splitArray(preorder,leftInorder.length+1,preorder.length-1);
        root.left = buildTree(leftPreorder,leftInorder);
        root.right = buildTree(rightPreorder,rightInorder);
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
    // 错误示范，处理数组时一定注意是否包含边界，边界的含义
    // 例如这里，是左闭右闭区间 i <= end 而不是 i < end
    private static int[] split(int[] nums, int start, int end) {
        int size = end - start + 1;
        int[] result = new int[size];
        for (int i = start; i < end; i++) {
            result[i - start] = nums[i];
        }
        return result;
    }
}
