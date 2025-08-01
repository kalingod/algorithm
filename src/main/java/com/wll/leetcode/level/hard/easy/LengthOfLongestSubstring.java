package com.wll.leetcode.level.hard.easy;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LengthOfLongestSubstring {
    public static void main(String[] args) {
        String s = "abcdca";
        lengthOfLongestSubstring(s);

    }

    public static int lengthOfLongestSubstring(String s) {
        if (s == null) {
            return 0;
        }
        int maxResult = 0;
        Set<Character> tool = new HashSet();
        int left = 0;
        int right = 0;
        for (; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            while (tool.contains(rightChar)){
                tool.remove(s.charAt(left));
                left++;
            }
            tool.add(s.charAt(right));
            maxResult = Integer.max(right-left,maxResult);
        }
        return maxResult;
    }
}
