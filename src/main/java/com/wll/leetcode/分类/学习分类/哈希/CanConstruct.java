package com.wll.leetcode.分类.学习分类.哈希;

import java.util.HashMap;
import java.util.Map;

/**
 * @author wuyuele
 * @date 2025/6/17 12:10
 * @description 给你两个字符串：ransomNote 和 magazine ，判断 ransomNote 能不能由 magazine 里面的字符构成。
 * <p>
 * 如果可以，返回 true ；否则返回 false 。
 * <p>
 * magazine 中的每个字符只能在 ransomNote 中使用一次。
 * <p>
 * 本质上是在magazine中快速搜索ransomNote中的字符串
 */
public class CanConstruct {
    public boolean canConstruct(String ransomNote, String magazine) {
        if (magazine == null || magazine.isEmpty()) {
            return false;
        }
        char[] magazines = magazine.toCharArray();

        Map<Character, Integer> tools = new HashMap<>();
        for (char ch : magazines) {
            tools.put(ch, tools.getOrDefault(ch, 0) + 1);
        }
        char[] ransomNotes = ransomNote.toCharArray();

        for (char ch : ransomNotes) {
            if (!tools.containsKey(ch) || tools.get(ch) == 0) return false;
            tools.put(ch, tools.getOrDefault(ch, 0) - 1);
        }
        return true;
    }
}
