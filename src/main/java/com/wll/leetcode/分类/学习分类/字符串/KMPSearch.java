package com.wll.leetcode.分类.学习分类.字符串;

/**
 * @author wuyuele
 * @date 2025/6/13 15:51
 * @description KMP 算法的简单实现
 */
public class KMPSearch {

    public static void main(String[] args) {

    }

    public int strStr(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        char[] s = text.toCharArray();
        char[] p = pattern.toCharArray();
        int[] lps = computeLPS(pattern);
        int i = 0, j = 0;
        while (i < n) {
            if (s[i] == p[j]) {
                i++;
                j++;
                if (j == m) return i - j;
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        return -1;
    }

    private int[] computeLPS(String str) {
        if (str == null) return null;
        char[] arr = str.toCharArray();
        int size = str.length();
        int[] lps = new int[size];
        lps[0] = 0;
        int len = 0;
        int i = 1;
        while (i < size) {
            if (arr[len] == arr[i]) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
}
