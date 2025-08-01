package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author wuyuele
 * @date 2025/6/30 16:48
 * @description
 */
public class IsValidBST {
    TreeNode pre = null;

    public boolean isValidBST1(TreeNode root) {
        if (root == null) return true;
        boolean left = isValidBST(root.left);
        if (!left) {
            return false;
        }
        if (pre != null && pre.val >= root.val) {
            return false;
        }
        pre = root;
        return isValidBST(root.right);
    }

    public boolean isValidBST(TreeNode root) {
        TreeNode pre = null;
        if (root == null) return true;
        Deque<TreeNode> deque = new ArrayDeque<>();
        while (root != null || !deque.isEmpty()) {
            while (root != null) {
                deque.push(root);
                root = root.left;
            }
            TreeNode top = deque.pop();
            if (pre != null && pre.val >= top.val) {
                return false;
            }
            root = top.right;
            pre = top;
        }
        return true;
    }


}
