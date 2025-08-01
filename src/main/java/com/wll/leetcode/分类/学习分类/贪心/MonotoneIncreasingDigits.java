package com.wll.leetcode.分类.学习分类.贪心;

import java.util.Arrays;

/**
 * @author wuyuele
 * @date 2025/7/9 17:42
 * @description 当且仅当每个相邻位数上的数字 x 和 y 满足 x <= y 时，我们称这个整数是单调递增的。
 * <p>
 * 给定一个整数 n ，返回 小于或等于 n 的最大数字，且数字呈 单调递增 。
 */
public class MonotoneIncreasingDigits {
    public int monotoneIncreasingDigits(int n) {
        int[] split = split(n);
        int mark = split.length;
        for (int i = split.length - 1; i > 0; i--) {
            if (split[i - 1] > split[i]) {
                split[i - 1]--;
                mark = i;
            }
        }
        for (int i = mark; i < split.length; i++) {
            split[i] = 9;
        }
        int sum = 0;
        for (int i = 0; i < split.length; i++) {
            sum *= 10;
            sum += split[i];
        }
        return sum;
    }

    public int[] split(int n) {
        int[] nums = new int[32];
        Arrays.fill(nums, 10);
        int index = 31;
        while (n > 0) {
            int num = n % 10;
            nums[index] = num;
            n = n / 10;
            index--;
        }
        int[] result = new int[31 - index];
        System.arraycopy(nums, index + 1, result, 0, 31 - index);
        return result;
    }

    public static void main(String[] args) {

        int[] split = new MonotoneIncreasingDigits().split(1234);

        Arrays.stream(split).forEach(System.out::println);


    }

}
