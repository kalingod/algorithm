package com.wll.leetcode.level.hard.easy.mid;

public class MaxArea {
    public static void main(String[] args) {

    }

    public int maxArea(int[] height) {

        if (height == null || height.length == 0) {
            return 0;
        }
        int result = 0;
        int left = 0;
        int right = height.length - 1;
        while (left < right) {
            if (height[left] < height[right]) {
                int area = height[left] * (right - left);
                result = Integer.max(result, area);
                left++;
            } else {
                int area = height[right] * (right - left);
                result = Integer.max(result, area);
                right--;
            }
        }
        return result;
    }
}
