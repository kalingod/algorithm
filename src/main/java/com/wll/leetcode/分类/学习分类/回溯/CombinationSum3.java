package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/2 17:17
 * @description 找出所有相加之和为 n 的 k 个数的组合，且满足下列条件：
 * <p>
 * 只使用数字1到9
 * 每个数字 最多使用一次
 * 返回 所有可能的有效组合的列表 。该列表不能包含相同的组合两次，组合可以以任何顺序返回。
 */
public class CombinationSum3 {

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        backtracing(k, n, 1, new ArrayList<>(), result);
        return result;
    }

    void backtracing(int k, int n, int s, List<Integer> path, List<List<Integer>> result) {
        int sum = sum(path);
        if (sum > n) {
            return;
        }
        if (path.size() == k) {
            if (sum == n) {
                result.add(new ArrayList<>(path));
            }
            return;
        }
        for (int i = s; i <= 9 - (k - path.size()) + 1; i++) {
            path.add(i);
            backtracing(k, n, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    public int sum(List<Integer> path) {
        int result = 0;
        for (int i : path) {
            result += i;
        }
        return result;
    }
}
