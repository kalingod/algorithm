package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayList;
import java.util.List;

/**
 * 二叉树的所有路径
 */
public class BinaryTreePaths {
    public List<String> binaryTreePaths(TreeNode root) {
        if (root==null) return new ArrayList<>();
        List<Integer> path =new ArrayList<>();
        List<String> result =new ArrayList<>();
        travel(root,path,result);
        return result;
    }

    public void travel(TreeNode node, List<Integer> path, List<String> result) {
        path.add(node.val);
        if (node.left == null && node.right == null) {
            result.add(toString(path));
            return;
        }
        if (node.left != null) {
            travel(node.left, path, result);
            path.remove(path.size() - 1);
        }
        if (node.right != null) {
            travel(node.right, path, result);
            path.remove(path.size() - 1);
        }
    }
    public String toString(List<Integer> path) {
        if (path == null || path.isEmpty()) {
            return null;
        }

        ArrayList<Integer> temp = new ArrayList<>(path);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(temp.get(0));
        temp.remove(0);
        for (Integer val : temp) {
            stringBuffer.append("->");
            stringBuffer.append(val);
        }
        return stringBuffer.toString();
    }
}
