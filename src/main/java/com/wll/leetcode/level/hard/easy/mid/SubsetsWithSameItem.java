package com.wll.leetcode.level.hard.easy.mid;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 求一个集合的子集，集合中可能有相同值的元素
 */
public class SubsetsWithSameItem {

    public static void main(String[] args) {

    }


    public List<List<Integer>> subsetsWithDup(int[] nums) {
        if (nums == null || nums.length == 0) return new ArrayList<>();
        Arrays.sort(nums);
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtracing(nums, 0, path, result);
        return result;
    }

    public void backtracing(int[] nums, int startIndex, List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = startIndex; i < nums.length; i++) {
            if (i > startIndex && nums[i] == nums[i - 1]) continue;
            path.add(nums[i]);
            backtracing(nums, i + 1, path, result);
            path.remove(path.size() - 1);
        }

    }
}
