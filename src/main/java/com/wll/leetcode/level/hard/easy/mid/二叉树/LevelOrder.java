package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * 二叉树的层序遍历
 * 1.核心思想，借助一个队列的结构，从root开始，处理本层且让下一层入队（因为正在处理本层，肯定可以找到下一层的）
 * 2.每次处理某层时候，记录下来本层有n个元素，然后出队n个就可以，这时候不断的将要出队的元素的左右孩子入队，队列再变大，但是先进先出保证了，n个都是本层的
 */
public class LevelOrder {
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> tool = new ArrayDeque<>();
        tool.add(root);
        while (!tool.isEmpty()) {
            List<Integer> subResult = new ArrayList<>();
            // 本层有多少个
            int size = tool.size();
            for (int i = 0; i < size; i++) {
                TreeNode top = tool.poll();
                subResult.add(top.val);
                if (top.left != null) {
                    tool.add(top.left);
                }
                if (top.right != null) {
                    tool.add(top.right);
                }
            }
            result.add(subResult);
        }
        return result;
    }
}
