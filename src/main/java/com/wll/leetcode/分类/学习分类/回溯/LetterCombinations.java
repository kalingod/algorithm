package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author wuyuele
 * @date 2025/7/2 17:49
 * @description 给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。
 * <p>
 * 给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。
 */
public class LetterCombinations {
    public static Map<Integer, String> letters = new HashMap<>();

    static {
        letters.put(2, "abc");
        letters.put(3, "def");
        letters.put(4, "ghi");
        letters.put(5, "jkl");
        letters.put(6, "mno");
        letters.put(7, "opqs");
        letters.put(8, "tuv");
        letters.put(9, "wxyz");
    }

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) return result;
        backtracing(digits.length(), 0, digits, new StringBuffer(), result);
        return result;
    }

    public void backtracing(int k, int i, String digits, StringBuffer path, List<String> result) {
        if (path.length() == k) {
            result.add(path.toString());
            return;
        }

        String s = letters.get(digits.charAt(i) - '0');
        char[] lets = s.toCharArray();
        for (Character c : lets) {
            path.append(c);
            backtracing(k, i + 1, digits, path, result);
            path.deleteCharAt(path.length() - 1);
        }
    }

    public static void main(String[] args) {
        new LetterCombinations().letterCombinations("23");
    }
}
