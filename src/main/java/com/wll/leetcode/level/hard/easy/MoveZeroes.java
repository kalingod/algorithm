package com.wll.leetcode.level.hard.easy;

public class MoveZeroes {

    public static void main(String[] args) {
        int[] nums = {0,1,0,3,12};
        moveZeroes(nums);
    }

    public static void moveZeroes(int[] nums) {
        int zerosNums = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                zerosNums++;
            } else {
                nums[i - zerosNums] = nums[i];
            }
        }
        for (int j = nums.length - zerosNums; j < nums.length; j++) {
            nums[j] = 0;
        }
    }
}
