package com.wll.leetcode.level.hard.easy.mid;

import java.util.ArrayList;
import java.util.List;

/**
 * 组合求和，给定数组int[] nums,找到和为target的所有组合，nums无重复，元素可以重复选取
 */
public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        if (candidates == null || candidates.length == 0) return new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtracing(candidates, target, 0, 0, path, result);
        return result;
    }

    public void backtracing(int[] candidates, int target, int sum, int startIndex, List<Integer> path, List<List<Integer>> result) {
        if (sum > target) return;
        if (sum == target) result.add(new ArrayList<>(path));
        for (int i = startIndex; i < candidates.length; i++) {
            if (candidates[i]>target) return;
            path.add(candidates[i]);
            sum = sum + candidates[i];
            backtracing(candidates, target, sum, i, path, result);
            sum = sum - candidates[i];
            path.remove(path.size() - 1);
        }
    }

}
