package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * @author wuyuele
 * @date 2025/6/25 16:31
 * @description 1.如何判断一颗二叉树是不是完全二叉树？
 */
public class Skill {

    public static void main(String[] args) {
        Queue<Integer> queue = new ArrayDeque<>();
        Integer peek = queue.peek();


    }

    public boolean isPretty(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        boolean hasNull = false;
        while (!queue.isEmpty()) {
            TreeNode head = queue.poll();
            if (head == null) {
                hasNull = true;
            } else {
                if (hasNull) {
                    return false;
                }
            }
            queue.add(head.left);
            queue.add(head.right);
        }
        return true;
    }
}
