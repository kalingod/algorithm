package com.wll.leetcode.level.hard.easy.mid;

import javafx.scene.transform.Scale;

import java.util.*;
import java.util.stream.Collectors;

public class LetterCombinations {
    public static void main(String[] args) {
        letterCombinations("");
    }

    private static Map<String, String> letters = new HashMap<>();

    static {
        letters.put("2", "abc");
        letters.put("3", "def");
        letters.put("4", "ghi");
        letters.put("5", "jkl");
        letters.put("6", "mno");
        letters.put("7", "pqrs");
        letters.put("8", "tuv");
        letters.put("9", "wxyz");
    }


    public static List<String> letterCombinations(String digits) {
        if (digits==null|| digits.isEmpty()){
            return new ArrayList<>();
        }
        List<String> result = new ArrayList<>();
        backtracing(result, digits, 0, new StringBuffer());
        return result;
    }

    public static void backtracing(List<String> result, String digits, int index, StringBuffer path) {
        if (index == digits.length()) {
            result.add(path.toString());
            return;
        }
        String key = String.valueOf(digits.charAt(index));
        String s = letters.get(key);
        for (int i = 0; i < s.length(); i++) {
            path.append(s.charAt(i));
            backtracing(result, digits, index + 1, path);
            path.deleteCharAt(index);
        }
    }
}
