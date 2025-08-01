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
import java.util.List;

public class TreePanel extends JPanel {
    private final TreeNode root;
    private final Map<TreeNode, Point> nodePositions = new HashMap<>();
    private final Map<TreeNode, Color> nodeColors = new HashMap<>();
    private final List<Arrow> arrows = new ArrayList<>();
    private List<TreeNode> stackSnapshot = new ArrayList<>();

    public TreePanel(TreeNode root) {
        this.root = root;
    }

    public void highlightNode(TreeNode node, Color color) {
        nodeColors.put(node, color);
        repaint();
    }

    public void drawArrow(TreeNode from, TreeNode to, Color color) {
        arrows.add(new Arrow(from, to, color));
        repaint();
    }

    public void updateStack(List<TreeNode> stack) {
        this.stackSnapshot = new ArrayList<>(stack);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        nodePositions.clear();
        drawTree((Graphics2D) g, root, getWidth() / 2, 50, getWidth() / 4);
        drawArrows((Graphics2D) g);
        drawStack((Graphics2D) g);
    }

    private void drawTree(Graphics2D g, TreeNode node, int x, int y, int offset) {
        if (node == null) return;
        nodePositions.put(node, new Point(x, y));
        Color color = nodeColors.getOrDefault(node, Color.LIGHT_GRAY);
        g.setColor(color);
        g.fillOval(x - 15, y - 15, 30, 30);
        g.setColor(Color.BLACK);
        g.drawOval(x - 15, y - 15, 30, 30);
        g.drawString(String.valueOf(node.val), x - 5, y + 5);

        if (node.left != null) {
            g.drawLine(x, y, x - offset, y + 50);
            drawTree(g, node.left, x - offset, y + 50, offset / 2);
        }
        if (node.right != null) {
            g.drawLine(x, y, x + offset, y + 50);
            drawTree(g, node.right, x + offset, y + 50, offset / 2);
        }
    }

    private void drawArrows(Graphics2D g) {
        for (Arrow arrow : arrows) {
            Point from = nodePositions.get(arrow.from);
            Point to = nodePositions.get(arrow.to);
            if (from != null && to != null) {
                drawDashedArrow(g, from, to, arrow.color);
            }
        }
    }

    private void drawStack(Graphics2D g) {
        g.setColor(Color.BLACK);
        g.drawString("Stack:", getWidth() - 150, 30);
        int y = 50;
        for (TreeNode node : stackSnapshot) {
            g.setColor(Color.CYAN);
            g.fillRect(getWidth() - 150, y, 40, 30);
            g.setColor(Color.BLACK);
            g.drawRect(getWidth() - 150, y, 40, 30);
            g.drawString(String.valueOf(node.val), getWidth() - 135, y + 20);
            y += 40;
        }
    }

    private void drawDashedArrow(Graphics2D g, Point from, Point to, Color color) {
        Stroke oldStroke = g.getStroke();
        g.setColor(color);
        g.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{9}, 0));
        g.drawLine(from.x, from.y, to.x, to.y);
        g.setStroke(oldStroke);

        // Arrowhead
        double angle = Math.atan2(to.y - from.y, to.x - from.x);
        int len = 10;
        int x1 = (int) (to.x - len * Math.cos(angle - Math.PI / 6));
        int y1 = (int) (to.y - len * Math.sin(angle - Math.PI / 6));
        int x2 = (int) (to.x - len * Math.cos(angle + Math.PI / 6));
        int y2 = (int) (to.y - len * Math.sin(angle + Math.PI / 6));
        g.drawLine(to.x, to.y, x1, y1);
        g.drawLine(to.x, to.y, x2, y2);
    }

    private static class Arrow {
        TreeNode from, to;
        Color color;
        Arrow(TreeNode from, TreeNode to, Color color) {
            this.from = from;
            this.to = to;
            this.color = color;
        }
    }
}
