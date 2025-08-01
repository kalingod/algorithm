package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * @author wuyuele
 * @date 2025/6/26 16:03
 * @description 完全二叉树 的定义如下：在完全二叉树中，除了最底层节点可能没填满外，其余每层节点数都达到最大值，并且最下面一层的节点都集中在该层最左边的若干位置。若最底层为第 h 层（从第 0 层开始），则该层包含 1~ 2h 个节点。
 */
public class CountNodes {

    // 递归法
    public int countNodes1(TreeNode root) {
        if (root == null) return 0;
        int left = countNodes1(root.left);
        int right = countNodes1(root.right);
        return left + right + 1;
    }

    // BFS 层序遍历
    public int countNodes2(TreeNode root) {
        if (root == null) return 0;
        int size = 0;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode top = queue.poll();
            size++;
            if (top.left != null) {
                queue.add(top.left);
            }
            if (top.right != null) {
                queue.add(top.right);
            }
        }
        return size;
    }

    /**
     * 分割满二叉树用公式计算
     *
     * @param root
     * @return
     */
    public int countNodes(TreeNode root) {
        if (root == null) return 0;
        TreeNode left = root.left;
        TreeNode right = root.right;
        int leftDep = 0;
        int rightDep = 0;
        while (left != null) {
            left = left.left;
            leftDep++;
        }
        while (right != null) {
            right = right.right;
            rightDep++;
        }
        if (leftDep == rightDep) {
            return (2 << leftDep) - 1;
        }
        return countNodes(root.left) + countNodes(root.right)+1;
    }
}
