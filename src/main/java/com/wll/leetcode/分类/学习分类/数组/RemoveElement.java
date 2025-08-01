package com.wll.leetcode.分类.学习分类.数组;

/**
 * 删除数组中给定的元素
 * 双指针法，双指针其实只是辅助工具，本质是：一次遍历中，一个用来遍历，一个用来处理，双指针一般都是这个思路
 * 这里转化思路，移除指定的元素，等价于收集需要的元素，两个指针一个遍历，一个指向要放的位置
 */
public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int process = 0;
        int current = 0;
        for (; process < nums.length; process++) {
            if (nums[process] != val) {
                nums[current] = nums[process];
                current++;
            }
        }
        return current;
    }
}
