package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/4 21:24
 * @description
 *
 * 给你一个整数数组 nums ，数组中的元素 互不相同 。返回该数组所有可能的子集（幂集）。
 *
 * 解集 不能 包含重复的子集。你可以按 任意顺序 返回解集。
 */
public class Subsets {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        dsf(nums,0,new ArrayList<>(),res);
        return res;

    }
    public void dsf(int[] nums,int idx,List<Integer> path, List<List<Integer>> res){
        res.add(new ArrayList<>(path));
        for (int i=idx;i< nums.length;i++){
            path.add(nums[i]);
            dsf(nums,i+1,path,res);
            path.remove(path.size()-1);
        }
    }
}
