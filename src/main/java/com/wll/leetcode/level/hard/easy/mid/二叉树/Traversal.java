package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

/**
 * 二叉树的前中后序遍历,这里主要是迭代法
 * 核心：前中后其实都是深度优先遍历
 * 前：中、左、右，先遍历中节点，然后遍历整个子树、然后右子树，左右子树的遍历也是前序
 * 中：左、中、右
 * 后：左、右、中
 * <p>
 * 迭代法的核心是借助一些数据结构，做到上述的遍历过程
 */
public class Traversal {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        Stack<TreeNode> tool = new Stack<>();
        TreeNode courser = root;
        while (!tool.isEmpty() || courser != null) {
            while (courser != null) {
                result.add(courser.val);
                tool.push(courser);
                courser = courser.left;
            }
            TreeNode top = tool.pop();
            courser = top.right;
        }
        return result;
    }

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        TreeNode courser = root;
        Stack<TreeNode> tool = new Stack<>();
        while (!tool.isEmpty() || courser != null) {
            while (courser != null) {
                tool.push(courser);
                courser = courser.left;
            }
            TreeNode pop = tool.pop();
            result.add(pop.val);
            courser = pop.right;
        }
        return result;
    }

    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        TreeNode courser = root;
        Stack<TreeNode> tool = new Stack<>();
        TreeNode pre = null;
        while (!tool.isEmpty() || courser != null) {
            while (courser != null) {
                tool.push(courser);
                courser = courser.left;
            }
            // 弹出栈顶节点，但是不知道要不要收集结果，因为不知道是刚访问到这个节点，还是右子树访问后访问到这个节点，
            // 所以这里需要一个额外的变量记录之前访问过的节点
            TreeNode pop = tool.pop();
            if (pop.right != null && pre != pop.right) {
                tool.push(pop);
                courser = pop.right;
            } else {
                result.add(pop.val);
                pre = pop;
            }
        }
        return result;
    }


    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode q, TreeNode p) {
        TreeNode courser = root;
        Stack<TreeNode> tool = new Stack<>();
        TreeNode lastVisited = null;

        while (!tool.isEmpty() || courser != null) {
            int max = Integer.MAX_VALUE;
            while (courser != null) {
                tool.push(courser);
                courser = courser.left;
            }
            TreeNode pop = tool.pop();
            if (pop.right == null || lastVisited == pop.right) {
                if (pop == q || pop == p) {
                    if ((pop.right != null && pop.right.val == max) || (pop.left != null && pop.left.val == max)) {
                        return pop;
                    }
                    pop.val = max;
                }
                if (pop.right != null && pop.right.val == max && pop.left != null && pop.left.val == max) {
                    return pop;
                }
                if ((pop.right != null && pop.right.val == max) || (pop.left != null && pop.left.val == max)) {
                    pop.val = max;
                }
                lastVisited = pop;
            } else {
                tool.push(pop);
                courser = pop.right;
            }
        }
        return null;
    }

}
