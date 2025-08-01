package com.wll.leetcode.分类.学习分类.动态规划;

import com.wll.leetcode.common.ArrayUtils;

/**
 * @author wuyuele
 * @date 2025/7/29 20:48
 * @description
 */
public class CountSubstrings {
    public static void main(String[] args) {
        new CountSubstrings().countSubstrings2("abcbcad");
    }

    public int countSubstrings(String s) {
        if (s == null) return 0;
        int n = s.length();
        char[] chars = s.toCharArray();
        int count = 0;
        boolean[][] dp = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (chars[i] == chars[j]) {
                    if (j - i <= 1) {
                        dp[i][j] = true;
                    } else {
                        dp[i][j] = dp[i + 1][j - 1];
                    }
                    count += dp[i][j] ? 1 : 0;
                }
            }
        }
        return count;
    }

    public int countSubstrings1(String s) {
        if (s == null) return 0;
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            int r = i;
            int l = i;
            while (l >= 0 && r < s.length()) {
                if (s.charAt(r) == s.charAt(l)) {
                    r++;
                    l--;
                    count++;
                } else {
                    break;
                }
            }
        }
        return count;
    }


    public int countSubstrings2(String s) {
        if (s == null) return 0;
        int count = 0;
        int n = s.length();
        for (int i = 0; i < 2 * n - 1; i++) {
            int left = i / 2;
            int right = left + i % 2;
            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
                count++;
            }
        }
        return count;
    }

}
