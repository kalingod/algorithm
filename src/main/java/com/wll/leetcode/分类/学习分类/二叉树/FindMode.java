package com.wll.leetcode.分类.学习分类.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/6/30 17:30
 * @description 给你一个含重复值的二叉搜索树（BST）的根节点 root ，找出并返回 BST 中的所有 众数（即，出现频率最高的元素）。
 * 如果树中有不止一个众数，可以按 任意顺序 返回。
 * 假定 BST 满足如下定义：
 * 结点左子树中所含节点的值 小于等于 当前节点的值
 * 结点右子树中所含节点的值 大于等于 当前节点的值
 * 左子树和右子树都是二叉搜索树
 */
public class FindMode {
    public int[] findMode(TreeNode root) {
        List<Integer> modes = new ArrayList<>();
        int maxCnt = 0;
        int curCnt = 0;
        TreeNode pre = null;
        Deque<TreeNode> deque = new ArrayDeque<>();
        while (root != null || !deque.isEmpty()) {
            while (root != null) {
                deque.push(root);
                root = root.left;
            }
            TreeNode top = deque.pop();
            if (pre == null || pre.val != top.val) {
                curCnt = 1;
            } else {
                curCnt++;
            }
            if (curCnt > maxCnt) {
                modes.clear();
                modes.add(top.val);
                maxCnt = curCnt;
            } else if (curCnt == maxCnt) {
                modes.add(top.val);
            }
            pre = top;
            root = top.right;
        }
        int[] result =new int[modes.size()];
        for (int i=0;i<result.length;i++){
            result[i]=modes.get(i);
        }
        return result;
    }
}
