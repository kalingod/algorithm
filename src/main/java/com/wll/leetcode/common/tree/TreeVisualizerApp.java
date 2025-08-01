package com.wll.leetcode.common.tree;

/**
 * @author wuyuele
 * @date 2025/6/25 15:10
 * @description TODO: 简要说明该类的作用
 */
import com.wll.leetcode.common.TreeNode;

import javax.swing.*;

public class TreeVisualizerApp {
    public static void main(String[] args) {
        // 构建测试树结构：
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3));

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tree Traversal Visualizer");
            TreePanel panel = new TreePanel(root);
            frame.add(panel);
            frame.setSize(900, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

            TreeTraversalVisualizer visualizer = new TreeTraversalVisualizer(panel);
            visualizer.traverse(root);
        });
    }
}
