package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * @author wuyuele
 * @date 2025/6/25 17:15
 * @description 翻转二叉树，或者叫镜像二叉树
 */
public class InvertTree {

    public TreeNode invertTree(TreeNode root) {
        if (root==null) return root;
        swap(root);
        invertTree(root.right);
        invertTree(root.left);

        //也可以如下的写法
        //invertTree(root.right);
        //invertTree(root.left);
        return root;
    }

    public void swap(TreeNode root){
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
    }
}
