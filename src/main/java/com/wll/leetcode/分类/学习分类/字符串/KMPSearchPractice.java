package com.wll.leetcode.分类.学习分类.字符串;

/**
 * @author wuyuele
 * @date 2025/6/18 17:01
 * @description 对应题目的练习，随时删除清理，每次练习在这里
 */
public class KMPSearchPractice {

    public int strStr(String text, String pattern) {
        char[] texts = text.toCharArray();
        char[] patterns = pattern.toCharArray();
        int i = 0;
        int j = 0;
        int n = texts.length;
        int m = patterns.length;
        int[] lps = computeLPS(pattern);
        while (i < n) {
            if (texts[i] == patterns[j]) {
                i++;
                j++;
                if (j == m) return i - m;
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
    private int[] computeLPS(String pattern) {
        if (pattern == null || pattern.isEmpty()) return null;
        char[] patterns = pattern.toCharArray();
        int n = pattern.length();
        int[] lps = new int[n];
        lps[0] = 0;
        int i = 1;
        int len = 0;
        while (i < n) {
            if (patterns[i] == patterns[len]) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len-1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
}
