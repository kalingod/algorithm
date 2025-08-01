package com.wll.leetcode.分类.学习分类.字符串;

/**
 * 字符串搜素，给定字符s,给定target,判定是否在s内
 */
public class SearchStr {

    public int match(String s, String target) {
        if (s.length() < target.length()) return -1;

        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < target.length(); j++) {
                if (target.charAt(j) != s.charAt(i)) {
                    break;
                }
                if (j == target.length() - 1) {
                    return i;
                }
            }
        }
        return -1;
    }
}
