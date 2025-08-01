package com.wll.leetcode.分类.学习分类.哈希;

/**
 * @author wuyuele
 * @date 2025/6/17 11:05
 * @description 给定两个数组 nums1 和 nums2 ，返回 它们的 交集 。输出结果中的每个元素一定是 唯一 的。我们可以 不考虑输出结果的顺序 。
 */
public class Intersection {
    public static void main(String[] args) {
        int[] intersection = intersection(new int[]{1, 2, 2, 1}, new int[]{2, 2});

        System.out.println(intersection);
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        int[] tools = new int[1001];
        int[] tempResult = new int[1001];
        int resultIndex = 0;

        for (int j : nums1) {
            tools[j] = 1;
        }

        for (int i : nums2) {
            if (tools[i] == 1) {
                tempResult[resultIndex++] = i;
                // 精髓都在这里，防治多次使用
                tools[i] = 0;
            }
        }
        int[] result = new int[resultIndex];
        System.arraycopy(tempResult, 0, result, 0, resultIndex);
        return result;
    }

}
