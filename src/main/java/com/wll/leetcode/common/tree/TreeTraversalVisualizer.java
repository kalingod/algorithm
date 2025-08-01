package com.wll.leetcode.common.tree;

/**
 * @author wuyuele
 * @date 2025/6/25 15:10
 * @description TODO: 简要说明该类的作用
 */
import com.wll.leetcode.common.TreeNode;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class TreeTraversalVisualizer {
    private final TreePanel panel;
    private final Deque<TreeNode> stack = new ArrayDeque<>();

    public TreeTraversalVisualizer(TreePanel panel) {
        this.panel = panel;
    }

    public void traverse(TreeNode root) {
        new Thread(() -> traverse(root, null)).start();
    }

    private void traverse(TreeNode node, TreeNode parent) {
        if (node == null) return;

        stack.push(node);
        updateVisuals(parent, node, Color.RED); // 前序访问
        sleep();

        traverse(node.left, node);

        updateVisuals(parent, node, Color.ORANGE); // 中序访问
        sleep();

        traverse(node.right, node);

        updateVisuals(parent, node, Color.GREEN); // 后序访问
        stack.pop();
        sleep();
    }

    private void updateVisuals(TreeNode from, TreeNode to, Color arrowColor) {
        if (from != null) {
            SwingUtilities.invokeLater(() -> panel.drawArrow(from, to, arrowColor));
        }
        SwingUtilities.invokeLater(() -> {
            panel.highlightNode(to, arrowColor);
            panel.updateStack(new ArrayList<>(stack));
        });
    }

    private void sleep() {
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

