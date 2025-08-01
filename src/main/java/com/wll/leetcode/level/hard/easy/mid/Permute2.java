package com.wll.leetcode.level.hard.easy.mid;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 全排列2，这里给的元素的集合数值可能是重复的
 */
public class Permute2 {
    public static void main(String[] args) {
        Permute2 permute2 =new Permute2();
        permute2.permuteUnique(new int[]{1,1,2});
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        if (nums == null || nums.length == 0) return new ArrayList<>();
        Arrays.sort(nums);
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtracing(nums, new boolean[nums.length], path, result);
        return result;
    }
    public void backtracing(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> result) {
        if (path.size() == nums.length){
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1] && used[i-1]==false){
                continue;
            }
            if (used[i]) continue;
            path.add(nums[i]);
            used[i] = true;
            backtracing(nums, used, path, result);
            used[i] = false;
            path.remove(path.size() - 1);
        }
    }

}
