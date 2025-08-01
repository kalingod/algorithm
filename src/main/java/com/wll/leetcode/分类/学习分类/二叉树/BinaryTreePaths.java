package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/6/26 17:17
 * @description 给你一个二叉树的根节点 root ，按 任意顺序 ，返回所有从根节点到叶子节点的路径。
 * <p>
 * 叶子节点 是指没有子节点的节点。
 * <p>
 * 典型的回溯
 */
public class BinaryTreePaths {

    private static String symbol = "->";

    public List<String> binaryTreePaths(TreeNode root) {
        List<String> res = new ArrayList<>();
        if (root == null) return res;
        dfs(root, new ArrayList<>(), res);
        return res;
    }

    private void dfs1(TreeNode root, List<Integer> paths, List<String> res) {
        paths.add(root.val);
        if (root.left == null && root.right == null) {
            res.add(build(paths));
            return;
        }
        if (root.left != null) {
            dfs1(root.left, paths, res);
            paths.remove(paths.size() - 1);
        }
        if (root.right != null) {
            dfs1(root.right, paths, res);
            paths.remove(paths.size() - 1);
        }
    }


    private void dfs(TreeNode root, List<Integer> paths, List<String> res) {
        paths.add(root.val);
        if (root.right == null && root.left == null) {
            res.add(build(paths));
        } else {
            if (root.left != null) dfs(root.left, paths, res);
            if (root.right != null) dfs(root.right, paths, res);
        }
        paths.remove(paths.size() - 1);
    }


    private String build(List<Integer> paths) {
        StringBuilder info = new StringBuilder();
        for (int i = 0; i < paths.size() - 1; i++) {
            info.append(paths.get(i)).append(symbol);
        }
        info.append(paths.get(paths.size() - 1));
        return info.toString();
    }
}
