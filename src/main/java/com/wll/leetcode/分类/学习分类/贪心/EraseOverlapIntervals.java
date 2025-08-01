package com.wll.leetcode.分类.学习分类.贪心;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author wuyuele
 * @date 2025/7/9 11:35
 * @description 给定一个区间的集合 intervals ，其中 intervals[i] = [starti, endi] 。返回 需要移除区间的最小数量，使剩余区间互不重叠 。
 * <p>
 * 注意 只在一点上接触的区间是 不重叠的。例如 [1, 2] 和 [2, 3] 是不重叠的。
 */
public class EraseOverlapIntervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> {
            return a[0] - b[0];
        });
        int[] pre = intervals[0];
        int count = 0;
        for (int i = 1; i < intervals.length; i++) {
            int[] cur = intervals[i];
            if (cur[0] < pre[1]) {
                count++;
                if (cur[1] < pre[1]) {
                    pre = cur;
                }
            } else {
                pre = cur;
            }
        }
        return count;
    }


}
