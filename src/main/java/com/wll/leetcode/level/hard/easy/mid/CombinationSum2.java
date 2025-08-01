package com.wll.leetcode.level.hard.easy.mid;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 给定int[] candidates, int target,返回和为target的组合，每个元素只能使用一次，candidates可能会重复
 */
public class CombinationSum2 {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        List<Integer> path = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[candidates.length];
        backtracing(candidates, target, 0, 0, used, path, result);
        return result;
    }

    public void backtracing(int[] candidates, int target, int startIndex, int sum, boolean[] used, List<Integer> path, List<List<Integer>> result) {
        if (sum > target) return;
        if (sum == target) result.add(new ArrayList<>(path));

        for (int i = startIndex; i < candidates.length; i++) {
            if (i >= 1 && candidates[i] == candidates[i - 1] && !used[i - 1]) {
                continue;
            }
            path.add(candidates[i]);
            sum += candidates[i];
            used[i] = true;
            backtracing(candidates, target, i + 1, sum, used, path, result);
            used[i] = false;
            sum -= candidates[i];
            path.remove(path.size() - 1);
        }
    }
}
