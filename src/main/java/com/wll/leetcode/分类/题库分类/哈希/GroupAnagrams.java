package com.wll.leetcode.分类.题库分类.哈希;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author wuyuele
 * @date 2025/6/13 16:33
 * @description 给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。
 * <p>
 * 字母异位词 是由重新排列源单词的所有字母得到的一个新单词。
 * <p>
 * 核心思路：统计每个单词中26个字母出现的次数，字母异位词组一定是相同的
 */

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        if (strs == null || strs.length == 0) return result;
        Map<String, List<String>> groups = new HashMap<>();
        for (String str : strs) {
            String key = computeKey(str);
            if (groups.containsKey(key)) {
                groups.get(key).add(str);
            } else {
                List<String> temp = new ArrayList<>();
                temp.add(str);
                groups.put(key, temp);
            }
        }
        return new ArrayList<>(groups.values());
    }

    private String computeKey(String source) {
        int[] info = new int[26];
        char[] chars = source.toCharArray();
        for (char aChar : chars) {
            int index = aChar - 'a';
            info[index]++;
        }
        StringBuilder key = new StringBuilder();
        for (int i = 0; i < info.length; i++) {
            if (info[i] != 0) {
                key.append(i + 'a').append("-").append(info[i]);
            }
        }
        return key.toString();
    }
}
