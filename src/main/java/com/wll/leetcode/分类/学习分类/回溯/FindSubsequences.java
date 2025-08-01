package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author wuyuele
 * @date 2025/7/4 21:44
 * @description 给你一个整数数组 nums ，找出并返回所有该数组中不同的递增子序列，递增子序列中 至少有两个元素 。你可以按 任意顺序 返回答案。
 * <p>
 * 数组中可能含有重复元素，如出现两个整数相等，也可以视作递增序列的一种特殊情况。
 * <p>
 * 注意是子序列，元素的顺序不能变，不能排序后去重
 */
public class FindSubsequences {
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        dsf(nums, 0, new ArrayList<>(), res);
        return res;
    }

    public void dsf(int[] nums, int idx, List<Integer> path, List<List<Integer>> res) {
        if (path.size() >= 2) {
            res.add(new ArrayList<>(path));
        }
        Set<Integer> used = new HashSet<>();
        for (int i = idx; i < nums.length; i++) {
            if (used.contains(nums[i])) continue;
            if (!path.isEmpty() && nums[i] < path.get(path.size() - 1)) continue;
            used.add(nums[i]);
            path.add(nums[i]);
            dsf(nums, i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

}
