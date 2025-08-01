package com.wll.leetcode.level.hard.easy;

import java.util.Stack;

public class IsValid {


    public static void main(String[] args) {
        isValid("()");
    }
    public static boolean isValid(String s) {
        if (s.length() <= 1) {
            return false;
        }

        if (s.startsWith(")") ||s.startsWith("]")||s.startsWith("}")){
            return false;
        }
        char[] charArray = s.toCharArray();
        Stack<Character> record = new Stack<>();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == '(' || charArray[i] == '[' || charArray[i] == '{') {
                record.push(charArray[i]);
            } else {
                if (record.isEmpty()){
                    return false;
                }
                if ((charArray[i] == ')' && record.pop() != '(') ||
                        (charArray[i] == ']' && record.pop() != '[') ||
                        (charArray[i] == '}' && record.pop() != '{')
                ) {
                    return false;
                }
            }
        }
        return record.isEmpty();
    }
}
