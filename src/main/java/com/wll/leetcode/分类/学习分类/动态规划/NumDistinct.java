package com.wll.leetcode.分类.学习分类.动态规划;

import java.util.Arrays;

/**
 * @author wuyuele
 * @date 2025/7/29 17:34
 * @description 给你两个字符串 s 和 t ，统计并返回在 s 的 子序列 中 t 出现的个数。
 * <p>
 * 测试用例保证结果在 32 位有符号整数范围内。
 */
public class NumDistinct {
    public int numDistinct(String s, String t) {
        if (s.length() < t.length()) return 0;
        int n = s.length();
        int m = t.length();
        long[][] dp = new long[n + 1][m + 1];
        for (int i = 0; i <= n; i++) dp[i][0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s.charAt(i-1) == t.charAt(j-1)) {
                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return (int) dp[n][m];
    }

}
