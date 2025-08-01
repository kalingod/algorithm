package com.wll.leetcode.分类.题库分类.哈希;

import java.util.HashMap;
import java.util.Map;

/**
 * @author wuyuele
 * @date 2025/6/13 16:18
 * @description 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。
 * <p>
 * 你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。
 * <p>
 * 你可以按任意顺序返回答案。
 */
public class AddTwoNum {

    public static void main(String[] args) {

    }

    public static int[] twoSum(int[] nums, int target) {
        if (nums == null) return new int[0];
        Map<Integer, Integer> condition = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int sub = target - nums[i];
            if (condition.containsKey(sub)) {
                return new int[]{i, condition.get(sub)};
            } else {
                condition.put(nums[i], i);
            }
        }
        return new int[0];
    }

}
