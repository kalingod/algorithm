package com.wll.leetcode.分类.学习分类.单调栈;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

/**
 * @author wuyuele
 * @date 2025/7/30 16:54
 * @description 给定 n 个非负整数，用来表示柱状图中各个柱子的高度。每个柱子彼此相邻，且宽度为 1 。
 * <p>
 * 求在该柱状图中，能够勾勒出来的矩形的最大面积。
 */
public class LargestRectangleArea {
    public int largestRectangleArea(int[] heights) {
        if (heights == null) return 0;
        int n = heights.length;
        if (n == 1) return heights[0];
        int[] arr =new int[n+2];
        arr[0]= 0;
        arr[n+1] =0;
        Deque<Integer> stack = new ArrayDeque<>();
        System.arraycopy(heights, 0, arr, 1, n);
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            while (!stack.isEmpty() && arr[i] < arr[stack.peek()]) {
                int mid = stack.pop();
                if (stack.isEmpty()) break;
                int leftIndex = stack.peek();
                max = Math.max((i - leftIndex - 1) * arr[mid], max);
            }
            stack.push(i);
        }
        return max;
    }

    public static void main(String[] args) {

    }
}
