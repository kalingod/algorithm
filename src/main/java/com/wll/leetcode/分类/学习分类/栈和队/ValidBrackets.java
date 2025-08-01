package com.wll.leetcode.分类.学习分类.栈和队;

import java.util.Stack;

/**
 * @author wuyuele
 * @date 2025/6/19 16:52
 * @description 给一组输入的括号判断是否是有效的括号
 */
public class ValidBrackets {
    public static boolean isValid1(String s) {
        if (s == null || s.length() <= 1) {
            return false;
        }
        if (s.startsWith("]") || s.startsWith(")") || s.startsWith("}")) return false;
        Stack<Character> tool = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '[' || s.charAt(i) == '(' || s.charAt(i) == '{') {
                tool.push(s.charAt(i));
            } else {
                if (tool.isEmpty()) {
                    return false;
                }
                if ((s.charAt(i) == ']' && tool.pop() != '[')
                        || (s.charAt(i) == ')' && tool.pop() != '(')
                        || (s.charAt(i) == '}' && tool.pop() != '{')) {
                    return false;
                }
            }
        }
        return tool.isEmpty();
    }

    public static boolean isValid(String s) {
        if (s == null || s.isEmpty()) return false;

        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if ((c == '(') || (c == '[') || (c == '{')) {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char pop = stack.pop();
                if ((c == ')' && pop != '(') || (c == ']' && pop != '[') || (c == '}' && pop != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
