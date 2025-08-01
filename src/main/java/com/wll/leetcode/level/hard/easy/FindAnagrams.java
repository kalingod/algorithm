package com.wll.leetcode.level.hard.easy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAnagrams {
    public List<Integer> findAnagrams(String s, String p) {
        if (s == null || p == null) {
            return new ArrayList<>();
        }
        int sLength = s.length();
        int pLength = p.length();
        if (sLength < pLength) {
            return new ArrayList<>();
        }
        List<Integer> result = new ArrayList<>();

        int[] sCounts = new int[26];
        int[] pCounts = new int[26];
        for (int i = 0; i < pLength; i++) {
//            sCounts[s.charAt(i)-'a'] = sCounts[s.charAt(i)-'a']+1;
//            pCounts[s.charAt(i)-'a'] = sCounts[s.charAt(i)-'a']+1;
            ++sCounts[s.charAt(i) - 'a'];
            ++pCounts[s.charAt(i) - 'a'];
        }

        if (Arrays.equals(sCounts, pCounts)) {
            result.add(0);
        }

        for (int j = 0; j < sLength - pLength; j++) {
//            sCounts[s.charAt(j)-'a'] = sCounts[s.charAt(j)-'a']-1;
//            pCounts[s.charAt(j+pLength)-'a'] = sCounts[s.charAt(j+pLength)-'a']+1;
            --sCounts[s.charAt(j) - 'a'];
            ++pCounts[s.charAt(j + pLength) - 'a'];

            if (Arrays.equals(sCounts, pCounts)) {
                result.add(j);
            }
        }
        return result;
    }
}
