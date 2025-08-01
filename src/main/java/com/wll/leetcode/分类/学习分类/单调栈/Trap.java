package com.wll.leetcode.分类.学习分类.单调栈;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/**
 * @author wuyuele
 * @date 2025/7/30 15:23
 * @description 给定 n 个非负整数表示每个宽度为 1 的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水。
 */
public class Trap {

    // 核心思路：某个凹槽或者框内能装多少水，由较短的一方决策
    // 单调栈是每次遇到一个能成槽的位置，都填充这个位置，横向填充
    // 双指针式每次填充以自己为底的单个向上的凹槽部分

    // 单调栈解法
    public int trap1(int[] height) {
        if (height == null || height.length <= 1) return 0;
        int area = 0;
        int n = height.length;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int right = height[i];
                int bottom = height[stack.pop()];
                if (stack.isEmpty()) break;
                int left = height[stack.peek()];
                area += (Math.min(left, right) - bottom) * (i - stack.peek() - 1);
            }
            stack.push(i);
        }
        return area;
    }


    /**
     * 双指针法
     * 每个元素的对应的格子最多能接多少水？
     * 左边或者右边最高元素中小的这个是边界，然后以自己的高度为底即可
     *
     * @param height
     * @return
     */
    public int trap(int[] height) {
        if (height == null || height.length <= 2) return 0;
        int l = 0, r = height.length - 1;
        int lMax = height[0];
        int rMax = height[r];
        int total = 0;
        while (l < r) {
            lMax = Math.max(lMax, height[l]);
            rMax = Math.max(rMax, height[r]);
            if (lMax <= rMax) {
                total += (lMax - height[l]);
                l++;
            } else {
                total += (rMax - height[r]);
                r--;
            }
        }
        return total;
    }
}
