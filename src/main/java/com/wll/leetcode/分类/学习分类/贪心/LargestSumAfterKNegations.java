package com.wll.leetcode.分类.学习分类.贪心;

import java.util.Arrays;

/**
 * @author wuyuele
 * @date 2025/7/8 17:24
 * @description 给你一个整数数组 nums 和一个整数 k ，按以下方法修改该数组：
 * <p>
 * 选择某个下标 i 并将 nums[i] 替换为 -nums[i] 。
 * 重复这个过程恰好 k 次。可以多次选择同一个下标 i 。
 * <p>
 * 以这种方式修改数组后，返回数组 可能的最大和 。
 */
public class LargestSumAfterKNegations {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int sum = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (k > 0 && nums[i] < 0) {
                nums[i] = -nums[i];
                k--;
            }
            sum += nums[i];
            min = Math.min(min, nums[i]);
        }

        if (k % 2 == 1) {
            sum += min * -2;
        }
        return sum;
    }

    public static void main(String[] args) {
        new LargestSumAfterKNegations().largestSumAfterKNegations(new int[]{2,-3,-1,5,-4},2);
    }
}
