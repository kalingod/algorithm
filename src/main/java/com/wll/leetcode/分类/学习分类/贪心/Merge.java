package com.wll.leetcode.分类.学习分类.贪心;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/9 16:06
 * @description 以数组 intervals 表示若干个区间的集合，其中单个区间为 intervals[i] = [starti, endi] 。请你合并所有重叠的区间，并返回 一个不重叠的区间数组，该数组需恰好覆盖输入中的所有区间 。
 */
public class Merge {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 0) return intervals;
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();

        int[] pre = intervals[0];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= pre[1]) {
                pre[1] = Math.max(pre[1], intervals[i][1]);
            } else {
                result.add(pre);
                pre = intervals[i];
            }
        }
        result.add(pre);
        return result.toArray(new int[0][0]);
    }

    public static void main(String[] args) {
        List<String> info = new ArrayList<>();

        info.add("123");
        info.add("456");
        info.add("789");

        String[] array = info.toArray(new String[0]);

        System.out.println(array);

    }

}
