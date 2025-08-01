package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

/**
 * 将有序数组转为一颗平衡的二叉搜索树
 * <p>
 * <p>
 * 重点在于证明这样做的正确性 TODO 补充详细的证明
 */
public class SortedArrayToBST {
    public TreeNode sortedArrayToBST(int[] nums) {
        if (nums == null) return null;
        return traversal(nums, 0, nums.length - 1);
    }
    private TreeNode traversal(int[] nums,int left,int right){
        if (left>right) return null;
        int mid = (left+right)/2;
        TreeNode root =new TreeNode(nums[mid]);
        root.left = traversal(nums,left,mid-1);
        root.right =traversal(nums,mid+1,right);
        return root;
    }

    private TreeNode helper(int[] nums, int left, int right) {

        if (left>right) return null;
        // 注意这里是下标
        // 因为数组下标是从0开始，（0+length）/2 int运算向下取整
        // 若数组长度是偶数，中间元素是两个（0+length）/2 表示的是左边的一个
        // 若数组长度是奇数，中间元素是两个（0+length）/2 表示的是中间元素的左边的一个
        int mid = (left + right) / 2;
        TreeNode root = new TreeNode(nums[mid]);

        // 注意这里参数 要-1 和 +1因为 mid已经处理过了
        TreeNode leftNode = helper(nums, left, mid - 1);
        TreeNode rightNode = helper(nums, mid + 1, right);
        root.left = leftNode;
        root.right = rightNode;
        return root;
    }


}
