package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * 修建二叉树，给定搜索树，给定闭区间，修剪二叉树，其值均子啊[n,m]内
 *
 * 核心是画个图，看思路，这里是递归法，迭代法待研究
 *
 */
public class TrimBST {
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null) return null;
        if (root.val<low){
            return trimBST(root.right,low,high);
        }
        if (root.val>high){
            return trimBST(root.left,low,high);
        }
        root.left= trimBST(root.left,low,high);
        root.right = trimBST(root.right,low,high);
        return root;
    }
}
