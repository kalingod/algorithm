package com.wll.leetcode.分类.学习分类.数组;

/**
 * 正整数的数组和一个正整数 ,给定数字nums，目标和target，找到子小长度的连续子数组，sum(sub(nums)) >= target,有则返回最小长度，无则返回0
 */
public class MinSubArrayLen {

    public int minSubArrayLen(int target, int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int left = 0;
        int right = 0;
        int sum = 0;
        int result = Integer.MAX_VALUE;
        for (; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                result = Math.min(result, right - left + 1);
                sum -= nums[left++];
            }
        }
        return result == Integer.MAX_VALUE ? 0 : result;
    }
}
