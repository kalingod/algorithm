package com.wll.leetcode.分类.学习分类.栈和队;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author wuyuele
 * @date 2025/6/20 16:30
 * @description 给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位。
 * <p>
 * 返回 滑动窗口中的最大值 。
 */
public class MaxSlidingWindow {

    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums.length == 1) {
            return nums;
        }
        int len = nums.length - k + 1;
        int[] res = new int[len];
        int index = 0;

        MyDeQueue deQueue = new MyDeQueue();
        for (int i = 0; i < k; i++) {
            deQueue.push(nums[i]);
        }
        res[index++] = deQueue.peek();

        for (int i = k; i < nums.length;i++) {
            deQueue.pop(nums[i - k]);
            deQueue.push(nums[i]);
            res[index++] = deQueue.peek();
        }
        return res;
    }

    static class MyDeQueue {
        private Deque<Integer> deque = new ArrayDeque<>();

        void pop(int val) {
            if (!deque.isEmpty() && val == deque.peek()) {
                deque.poll();
            }
        }

        void push(int val) {
            while (!deque.isEmpty() && deque.getLast() < val) {
                deque.removeLast();
            }
            deque.addLast(val);
        }

        int peek() {
            return deque.peek();
        }
    }


    // 暴力解法，双层循环
    public int[] maxSlidingWindow1(int[] nums, int k) {
        int[] result = new int[nums.length - k];
        for (int i = 0; i < nums.length - k; i++) {
            result[i] = max(nums, i, i + k);
        }
        return result;
    }

    private static int max(int[] nums, int l, int r) {
        int max = nums[l];
        for (int i = l; i <= r; i++) {
            if (nums[i] > max) max = i;
        }
        return max;
    }


}



