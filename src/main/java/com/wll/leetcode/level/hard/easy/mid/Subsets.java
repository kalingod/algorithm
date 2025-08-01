package com.wll.leetcode.level.hard.easy.mid;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> result= new ArrayList<>();
        backtracing(nums,0,path,result);
        return result;
    }

    public void backtracing(int[] nums, int startIndex, List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = startIndex; i < nums.length; i++) {
            path.add(nums[i]);
            backtracing(nums, i+1, path, result);
            path.remove(path.size() - 1);
        }
    }
}
