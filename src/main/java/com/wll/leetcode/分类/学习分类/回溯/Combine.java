package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/2 16:43
 * @description 给定两个整数 n 和 k，返回范围 [1, n] 中所有可能的 k 个数的组合。
 * <p>
 * 你可以按 任何顺序 返回答案。
 */
public class Combine {

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtracing(n, k, 1, new ArrayList<>(), result);
        return result;
    }

    void backtracing(int n, int k, int s, List<Integer> path, List<List<Integer>> result) {
        if (path.size() == k) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = s; i <= n - (k - path.size()) + 1; i++) {
            path.add(i);
            backtracing(n, k, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

}
