package com.wll.leetcode.level.hard.easy;

public class MajorityElement {
    public static void main(String[] args) {

    }

    public int majorityElement(int[] nums) {
        if (nums.length == 1) {
            return nums[1];
        }
        int candidate = nums[0];
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            // 没人坐老大你就是老大
            if (count == 0) {
                candidate = nums[i];
            }
            if (candidate == nums[i]) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }
}
