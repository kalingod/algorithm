package com.wll.leetcode.分类.学习分类.动态规划;

import java.util.Scanner;

/**
 * @author wuyuele
 * @date 2025/7/11 21:04
 * @description 0-1背包问题 letccode 无原题
 */
public class Backpack {
    public static void main(String[] args) {
        int[] weights = new int[]{2, 3, 4, 7, 5, 10, 3, 6};

        int[] values = new int[]{1, 3, 5, 9, 6, 7, 1, 4};

        int i = maxvalue1(weights, values, 40);
        System.out.println("max is:" + i);


    }

    public static int maxvalue1(int[] weights, int[] values, int capacity) {
        if (weights.length == 0 || values.length == 0) return 0;
        int n = values.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= capacity; j++)
                if (j < weights[i - 1]) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], values[i - 1] + dp[i - 1][j - weights[i - 1]]);
                }
        }

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= capacity; j++) {
                System.out.print(dp[i][j] + "|");
            }
            System.out.println();
        }
        return dp[n][capacity];
    }

    public static int maxvalue(int[] weights, int[] values, int capacity) {
        if (weights.length == 0 || values.length == 0) return 0;
        int n = values.length;
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < n; i++) {
            for (int j = capacity; j >= weights[i]; j--) {
                dp[j] = Math.max(dp[j], values[i] + dp[j - weights[i]]);
            }

        }
        return dp[capacity];
    }


}
