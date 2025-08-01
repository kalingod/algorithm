package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/2 18:33
 * @description 给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数 target 的 所有 不同组合 ，并以列表形式返回。你可以按 任意顺序 返回这些组合。
 * <p>
 * candidates 中的 同一个 数字可以 无限制重复被选取 。如果至少一个数字的被选数量不同，则两种组合是不同的。
 * <p>
 * 对于给定的输入，保证和为 target 的不同组合数少于 150 个。
 */
public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtracing(0, 0, candidates, target, new ArrayList<>(), result);
        return result;
    }

    void backtracing(int s, int sum, int[] candidates, int target, List<Integer> path, List<List<Integer>> result) {
        if (sum > target) return;
        if (sum == target) result.add(new ArrayList<>(path));
        for (int i = s; i < candidates.length; i++) {
            sum += candidates[i];
            path.add(candidates[i]);
            backtracing(i, sum, candidates, target, path, result);
            sum -= candidates[i];
            path.remove(path.size() - 1);
        }
    }
}
