package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * 二叉搜索树的最小公共祖先
 * <p>
 * 二叉搜索树的特性，若root 大于q,p 则公共祖先在左子树，小于q,p在右子树q<root<p root就是最小公共祖先
 */
public class BSTlowestCommonAncestor {
    public TreeNode lowestCommonAncestor1(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return null;
        if (root.val > p.val && root.val > q.val) {
            return lowestCommonAncestor1(root.left, p, q);
        } else if (root.val < p.val && root.val < q.val) {
            return lowestCommonAncestor1(root.right, p, q);
        } else {
            return root;
        }
    }


    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return null;
        while (root != null) {
            if (root.val > p.val && root.val > q.val) {
                root = root.left;
            } else if (root.val < p.val && root.val < q.val) {
                root = root.right;
            } else {
                return root;
            }
        }
        return null;
    }
}
