package com.wll.leetcode.分类.学习分类.字符串;

/**
 * @author wuyuele
 * @date 2025/6/19 15:09
 * @description 给定一个非空的字符串 s ，检查是否可以通过由它的一个子串重复多次构成。
 */
public class RepeatedSubstringPattern {

    public boolean repeatedSubstringPattern1(String s) {
        String doubled = s + s;
        String substring = doubled.substring(1, doubled.length() - 1);
        return substring.contains(s);
    }

    public boolean repeatedSubstringPattern(String s) {
        int[] lps = computeLPS(s);
        int n = s.length();
        int max = lps[n - 1];
        return max > 0 && n % (n - max) == 0;
    }

    private int[] computeLPS(String s) {
        if (s == null || s.isEmpty()) return null;
        char[] chars = s.toCharArray();
        int n = chars.length;
        int[] lps = new int[n];
        lps[0] = 0;
        int len = 0;
        int i = 1;
        while (i < n) {
            if (chars[i] == chars[len]) {
                len++;
                lps[i++] = len;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i++] = 0;
                }
            }
        }
        return lps;
    }
}
