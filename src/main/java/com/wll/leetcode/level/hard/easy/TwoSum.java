package com.wll.leetcode.level.hard.easy;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {
        int[] nums = new int[]{3, 2, 4};
        int[] ints = twoSum(nums, 6);
        System.out.println(ints[0] + "," + ints[1]);
    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> record = new HashMap<>();
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            int subResult = target - nums[i];
            if (record.get(subResult) != null) {
                result[0] = i;
                result[1] = record.get(subResult);
                return result;
            } else {
                record.put(nums[i], i);
            }
        }
        return result;
    }
}
