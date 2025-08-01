package com.wll.leetcode.level.hard.easy.mid.二叉树;

import com.wll.leetcode.common.TreeNode;

import java.util.Arrays;

/**
 * 构建最大的二叉树
 */
public class ConstructMaximumBinaryTree {

    public TreeNode constructMaximumBinaryTree(int[] nums) {
        if (nums == null || nums.length == 0) return null;
        int maxValueIndex = findMaxValueIndex(nums);
        int rootValue = nums[maxValueIndex];
        TreeNode root = new TreeNode(rootValue);
        int[] leftSub = split(nums,0,maxValueIndex-1);
        int[] rightSub = split(nums,maxValueIndex+1,nums.length-1);
        root.left = constructMaximumBinaryTree(leftSub);
        root.right = constructMaximumBinaryTree(rightSub);
        return root;
    }
    public static int[] split(int[] nums, int start, int end) {
        int size = end - start + 1;
        int[] result = new int[size];
        for (int i = start; i <= end; i++) {
            result[i - start] = nums[i];
        }
        return result;
    }
    public static int findMaxValueIndex(int[] nums) {
        int max = nums[0];
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
                index = i;
            }
        }
        return index;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{3,2,1,6,0,5};
        int maxValueIndex = findMaxValueIndex(nums);
        int[] leftSub = split(nums,0,maxValueIndex-1);
        int[] rightSub = split(nums,maxValueIndex+1,nums.length);
        System.out.println(maxValueIndex);
        System.out.println(Arrays.toString(leftSub));
        System.out.println(Arrays.toString(rightSub));

    }
}
