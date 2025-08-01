package com.wll.leetcode.分类.学习分类.栈和队;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

/**
 * @author wuyuele
 * @date 2025/6/20 17:22
 * @description 练习
 */
public class MaxSlidingWindowPractice {

    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums.length == 1) return nums;
        int[] res = new int[nums.length - k + 1];
        int index = 0;
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            if (!deque.isEmpty() && deque.getFirst() < i - k + 1) {
                deque.removeFirst();
            }
            while (!deque.isEmpty() && nums[deque.getLast()] < nums[i]) {
                deque.removeLast();
            }
            deque.addLast(i);
            if (i >= k - 1) {
                res[index++] = nums[deque.getFirst()];
            }
        }
        return res;

    }

    public int[] maxSlidingWindow1(int[] nums, int k) {
        if (nums.length == 1) return nums;
        int len = nums.length - k + 1;
        int[] res = new int[len];
        int index = 0;
        MyDeQueue deQueue = new MyDeQueue();
        for (int i = 0; i < k; i++) {
            deQueue.push(nums[i]);
        }
        res[index++] = deQueue.peek();
        for (int i = k; i < nums.length; i++) {
            deQueue.pop(nums[i - k]);
            deQueue.push(nums[i]);
            res[index++] = deQueue.peek();
        }
        return res;
    }

    static class MyDeQueue {
        private Deque<Integer> deque = new LinkedList<>();

        void pop(int val) {
            if (!deque.isEmpty() && val == deque.peek()) {
                deque.pop();
            }
        }

        void push(int val) {
            while (!deque.isEmpty() && val > deque.getLast()) {
                deque.removeLast();
            }
            deque.addLast(val);
        }

        int peek() {
            return deque.peek();
        }
    }

}
