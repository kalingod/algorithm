package com.wll.leetcode.level.hard.easy.mid;

import java.util.List;

public class Partition {
    public List<List<String>> partition(String s) {

        return null;


    }

    public void backtracing(String s, int startIndex, List<String> path, List<List<String>> result) {
        if (startIndex >= s.length()) return;


        for (int i = startIndex; i < s.length(); i++) {

            if (isHuiwen(s, startIndex, i)) {
                path.add(s.substring(startIndex, i));
            }
        }

    }


    public boolean isHuiwen(String s, int start, int end) {
        while (start < end) {
            if (s.charAt(start) == s.charAt(end)) {
                start++;
                end--;
            } else {
                return false;
            }
        }
        return false;
    }
}
