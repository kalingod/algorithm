package com.wll.leetcode.分类.学习分类.回溯;

import java.util.*;

/**
 * @author wuyuele
 * @date 2025/7/4 21:30
 * @description 给你一个整数数组 nums ，其中可能包含重复元素，请你返回该数组所有可能的 子集（幂集）。
 * <p>
 * 解集 不能 包含重复的子集。返回的解集中，子集可以按 任意顺序 排列。
 */
public class SubsetsWithDup {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        dsf(nums, 0, new ArrayList<>(), res);
        return res;
    }

    public void dsf(int[] nums, int idx, List<Integer> path, List<List<Integer>> res) {
        res.add(new ArrayList<>(path));
        Set<Integer> used = new HashSet<>();
        for (int i = idx; i < nums.length; i++) {
            if (used.contains(nums[i])) continue;
            path.add(nums[i]);
            used.add(nums[i]);

            dsf(nums, i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    public void dsf1(int[] nums, int idx, List<Integer> path, List<List<Integer>> res) {
        res.add(new ArrayList<>(path));
        for (int i = idx; i < nums.length; i++) {
            if (i > idx && nums[i] == nums[i - 1]) continue;
            path.add(nums[i]);
            dsf1(nums, i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }


}
