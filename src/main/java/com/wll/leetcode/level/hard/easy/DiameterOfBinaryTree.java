package com.wll.leetcode.level.hard.easy;

import com.wll.leetcode.common.TreeNode;

/**
 * 题目：二叉树任意两点之间的最大距离，不一定过根节点
 * <p>
 * 思路：遍历所有的节点，求每一个节点的的左子树的最大深度+右子树的最大深度，然后用一个全局变量记录下来最大的那个
 * 明显子问题是一个求最大深度的问题
 *
 * 注意：官方解法的脱裤子放屁，求以N为根节点的最大直径时候，就是左子树的最大深度+右子树的最大深度，脱裤子放屁先+1载减1
 */
public class DiameterOfBinaryTree {

    private int max = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        maxDeep(root);
        return max;
    }
    public int maxDeep(TreeNode root) {
        if (root == null) return 0;
        int left = maxDeep(root.left);
        int right = maxDeep(root.right);
        max = Integer.max(max, left + right + 1);
        return Integer.max(left, right) + 1;
    }
}
