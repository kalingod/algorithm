package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.*;

/**
 * @author wuyuele
 * @date 2025/6/25 15:30
 * @description 二叉树的几种遍历
 * <p>
 * 基本的原则都是先左再右，然后控制节点处理的位置
 * 遍历的顺序都是一直向左，且用栈记录遍历过的节点，栈顶就是最先处理子树的位置，对于任何一个子树也是这逻辑
 * <p>
 * 所以递归写法的一半模版就是下面的，两个循环，当前指针或要回溯的stack不空就继续执行，内部的while负责一直
 * 向左到最左的子树，并记录这个过程，到达最小子树后，开始处理栈顶的右子树，某个栈顶的右子树处理完，会继续向上处理
 */
public class Traversal {

    public static void main(String[] args) {

    }


    /**
     * 根前序遍历
     *
     * @param root
     * @return
     */
    public List<Integer> preOrder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Stack<TreeNode> trace = new Stack<>();
        TreeNode current = root;
        while (!trace.isEmpty() || current != null) {
            while (current != null) {
                res.add(current.val);
                trace.push(current);
                current = current.left;
            }
            current = trace.pop().right;
        }
        return res;
    }

    /**
     * 根中序遍历
     *
     * @return
     */
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Stack<TreeNode> trace = new Stack<>();
        TreeNode current = root;

        while (current != null || !trace.isEmpty()) {
            while (current != null) {
                trace.push(current);
                current = current.left;
            }

            TreeNode top = trace.pop();
            res.add(top.val);
            current = top.right;
        }
        return res;
    }

    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Stack<TreeNode> trace = new Stack<>();
        TreeNode current = root;
        TreeNode pre = null;
        while (!trace.isEmpty() || current != null) {
            while (current != null) {
                trace.push(current);
                current = current.left;
            }
            TreeNode top = trace.peek();
            if (top.right != null && top.right != pre) {
                current = top.right;
            } else {
                res.add(top.val);
                pre = trace.pop();
            }
        }
        return res;
    }

    /**
     * 层序遍历且记录每一层的具体数值
     *
     * @param root
     * @return
     */
    public List<List<Integer>> levelOrder1(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int len = queue.size();
            while (len > 0) {
                TreeNode head = queue.poll();
                level.add(head.val);
                if (head.left != null) {
                    queue.add(head.left);
                }
                if (head.right != null) {
                    queue.add(head.right);
                }
                len--;
            }
            res.add(level);
        }
        return res;
    }

    /**
     * 层序遍历-不分层单独展示
     *
     * @param root
     * @return
     */
    public List<Integer> levelOrder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode head = queue.poll();
            res.add(head.val);
            if (head.left != null) {
                queue.add(head.left);
            }
            if (head.right != null) {
                queue.add(head.right);
            }
        }
        return res;
    }

    public List<Integer> post1(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode pre = null;
        Deque<TreeNode> deque = new ArrayDeque<>();

        while (root != null || !deque.isEmpty()) {
            while (root != null) {
                deque.push(root);
                root = root.left;
            }
            TreeNode top = deque.peek();
            if (top.right != null && top.right != pre) {
                root = top.right;
            } else {
                result.add(top.val);
                pre = deque.pop();
            }
        }
        return result;
    }

    public List<Integer> post(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode pre = null;
        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.push(root);

        while (!deque.isEmpty()) {
            while (root != null) {
                deque.push(root);
                root = root.left;
            }
            TreeNode top = deque.peek();
            if (top.right != null && top.right != pre) {
                root = top.right;
            } else {
                result.add(top.val);
                pre = deque.pop();
            }
        }
        return result;
    }
}
