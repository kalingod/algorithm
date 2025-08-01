package com.wll.leetcode.分类.学习分类.回溯;

import java.util.*;

/**
 * @author wuyuele
 * @date 2025/7/3 21:41
 * @description 给定一个候选人编号的集合 candidates 和一个目标数 target ，找出 candidates 中所有可以使数字和为 target 的组合。
 * <p>
 * candidates 中的每个数字在每个组合中只能使用 一次 。
 * <p>
 * 注意：解集不能包含重复的组合。
 * <p>
 * 坑点：
 * 1.剪枝的条件别写错了 i>0 或者  i>= 1
 * 2.已使用条件是 !used[i-1] 不是 !used[i]
 * 3.递归下一个起点不要忘记 +1
 *
 * <p>
 * 技巧：求和类的也可以写成每次递减
 */
public class CombinationSum2 {

    public void backtracing1(int s, int sum, int target, int[] candidates, boolean[] used, List<Integer> path, List<List<Integer>> result) {
        if (sum > target) return;
        if (sum == target) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = s; i < candidates.length; i++) {
            if (candidates[i] > target) continue;
            if (i > 0 && candidates[i] == candidates[i - 1] && !used[i - 1]) {
                continue;
            }
            sum += candidates[i];
            path.add(candidates[i]);
            used[i] = true;
            backtracing1(i + 1, sum, target, candidates, used, path, result);
            used[i] = false;
            path.remove(path.size() - 1);
            sum -= candidates[i];

        }
    }


    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtracing(0, target,candidates, new boolean[candidates.length], new ArrayDeque<>(), result);
        return result;
    }

    public void backtracing(int s, int residue, int[] candidates, boolean[] used, Deque<Integer> path, List<List<Integer>> result) {
        if (residue == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        if (residue < 0) {
            return;
        }
        for (int i = s; i < candidates.length; i++) {
            if (residue < candidates[i]) break;
            if (i > 0 && candidates[i] == candidates[i - 1] && !used[i - 1]) {
                continue;
            }
            used[i] = true;
            path.add(candidates[i]);

            backtracing(i+1, residue - candidates[i], candidates, used, path, result);
            used[i] = false;
            path.removeLast();

        }
    }

}