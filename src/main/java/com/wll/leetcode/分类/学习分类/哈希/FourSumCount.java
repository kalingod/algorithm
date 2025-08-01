package com.wll.leetcode.分类.学习分类.哈希;

import java.util.HashMap;
import java.util.Map;

/**
 * @author wuyuele
 * @date 2025/6/17 11:35
 * @description 给你四个整数数组 nums1、nums2、nums3 和 nums4 ，数组长度都是 n ，请你计算有多少个元组 (i, j, k, l) 能满足：
 * <p>
 * 0 <= i, j, k, l < n
 * nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0
 * <p>
 * <p>
 * 因为这里的相加等于0 ，就可以看作加上一个相反数，也可以看作查找相反数，所以还是快速搜索类似的含义
 */
public class FourSumCount {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Integer, Integer> sum1 = new HashMap<>();
        int length = nums1.length;
        int result = 0;
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < length; j++) {
                int sum = nums1[i] + nums2[j];
                sum1.put(sum, sum1.getOrDefault(sum, 0) + 1);
            }
        }
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < length; j++) {
                int sum = nums3[i] + nums4[j];
                if (sum1.containsKey(-sum)) result = result + sum1.get(-sum);
            }
        }
        return result;
    }

}
