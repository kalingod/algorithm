package com.wll.leetcode.level.hard.easy;

import com.wll.leetcode.common.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PreOrderTraversal {
    /**
     * 解法一：
     * 核心是深度优先，要用栈存储要回溯的节点，重点是先要会用自然语言解这道题，然后再是用代码模拟实现
     * 从根节点入栈开始，这是迭代法，就会有个初始化的过程，有个正确的初始的值，才能迭代下去
     * 每次迭代，弹出根节点，然后存贮结果，此时根节点先存起来，符合根、左、右的顺序，然后，按照右、左的顺序将子节点（也就是左右子树）入栈，
     * 结合实际的演算可知，这样从root开始的话，每个左子树的根节点都会被遍历，然后右节点按照要回溯的顺序也已经正确入栈道，每次弹出一个节点，都是上述一样的操作
     * @param root
     * @return
     */
    public List<Integer> preorderTraversal1(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return null;
        }
        Stack<TreeNode> stack = new Stack();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode top = stack.pop();
            result.add(top.val);
            if (top.right != null) {
                stack.push(root.right);
            }

            if (top.left != null) {
                stack.push(root.left);
            }
        }
        return result;
    }

    /**
     * 解法二
     * 两层循环，外层表示的是某个子树，内层会先找到最小的子树，然后每次循环找最左的子树时候，都先记录当前节点值，也就是根节点，
     * 当找到最小子树后，开始处理右子树，也就是游标指向右子树，重复上述的过层，每天一遍，加深理解，用栈模拟递归本身就不容易理解
     *
     * @param root
     * @return
     */



}
