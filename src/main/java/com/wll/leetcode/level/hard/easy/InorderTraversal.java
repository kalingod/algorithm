package com.wll.leetcode.level.hard.easy;

import com.wll.leetcode.common.TreeNode;

import java.util.*;

public class InorderTraversal {
    public static void main(String[] args) {

    }

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result =new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        while (stack.size()>0||root!=null){
            while (root!=null){
                stack.push(root);
                root = root.left;
            }
            TreeNode pop = stack.pop();
            result.add(pop.val);
            root = pop.right;
        }
        return result;
    }
    public List<Integer> inorderTraversal1(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        helper(root,result);
        return  result;
    }

    public void helper(TreeNode root,List<Integer> result){
        if (root == null){
            return ;
        }
        helper(root.left,result);
        result.add(root.val);
        helper(root.right,result);
    }
}
