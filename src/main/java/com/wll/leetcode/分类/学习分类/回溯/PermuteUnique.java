package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/4 22:43
 * @description
 */
public class PermuteUnique {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        dsf(nums, new boolean[nums.length], new ArrayList<>(), res);
        return res;
    }

    public void dsf(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> res) {
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
            if (used[i]) continue;
            used[i] = true;
            path.add(nums[i]);
            dsf(nums, used, path, res);
            used[i] = false;
            path.remove(path.size() - 1);
        }
    }

}
