package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author wuyuele
 * @date 2025/6/30 18:11
 * @description 最近公共祖先
 */
public class LowestCommonAncestor {
    public TreeNode lowestCommonAncestor1(TreeNode root, TreeNode q, TreeNode p) {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor1(root.left, q, p);
        TreeNode right = lowestCommonAncestor1(root.right, q, p);

        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }


    // 标记法，子树有就标记自己之为max
    public TreeNode lowestCommonAncestor2(TreeNode root, TreeNode q, TreeNode p) {
        Deque<TreeNode> deque = new ArrayDeque<>();
        TreeNode pre = null;
        TreeNode cur = root;
        while (cur != null || !deque.isEmpty()) {
            while (cur != null) {
                deque.push(cur);
                cur = cur.left;
            }
            TreeNode peek = deque.peek();
            if (peek.right != null && peek.right != pre) {   // 右子树还没走
                cur = peek.right;
            } else {
                if (peek == q || peek == p) {
                    if ((peek.left != null && peek.left.val == Integer.MAX_VALUE) ||
                            (peek.right != null && peek.right.val == Integer.MAX_VALUE))
                        return peek;
                    peek.val = Integer.MAX_VALUE;
                } else if ((peek.left != null && peek.left.val == Integer.MAX_VALUE)
                        && (peek.right != null && peek.right.val == Integer.MAX_VALUE)) {
                    return peek;                                  // 自己带标，且某一侧也带标
                } else if ((peek.left != null && peek.left.val == Integer.MAX_VALUE)
                        || (peek.right != null && peek.right.val == Integer.MAX_VALUE)) {
                    peek.val = Integer.MAX_VALUE;                 // 仅一侧标，把自己也标
                }
                pre = deque.pop();                           // 回溯
            }
        }
        return null;
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode q, TreeNode p) {
        if (root.val > q.val && root.val > p.val) return lowestCommonAncestor(root.left, q, p);
        if (root.val < q.val && root.val < p.val) return lowestCommonAncestor(root.right, q, p);
        return root;
    }


}
