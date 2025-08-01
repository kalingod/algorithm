package com.wll.leetcode.分类.学习分类.字符串;

public class ReverseWords {


    public String reverseWords(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;
        // 1.压缩去除空格
        int slow = 0;
        int fast = 0;
        while (fast < n && chars[fast] == ' ') fast++;
        while (fast < n) {
            while (fast < n && chars[fast] != ' ') chars[slow++] = chars[fast++];
            while (fast < n && chars[fast] == ' ') fast++;
            if (fast < n) chars[slow++] = ' ';
        }
        // slow是长度，下标是-1
        reverse(chars, 0, slow - 1);
        int start = 0;
        for (int i = 0; i <= slow; i++) {
            if (i == slow || chars[i] == ' ') {
                reverse(chars, start, i - 1);
                start = i + 1;
            }
        }
        return new String(chars, 0, slow);
    }

    private void reverse(char[] chars, int l, int r) {
        while (l < r) {
            char temp = chars[l];
            chars[l++]=chars[r];
            chars[r--] = temp;
        }
    }


    // 开辟了额外的空间
    public String reverseWords1(String s) {
        if (s == null || s.isEmpty()) return "";
        int i = s.length() - 1;
        StringBuilder result = new StringBuilder();
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') i--;
            // 第一个单词的前缀不处理
            if (i < 0) break;
            int end = i;

            while (i >= 0 && s.charAt(i) != ' ') i--;

            if (result.length() > 0) result.append(" ");
            for (int k = i + 1; k <= end; k++) {
                result.append(s.charAt(k));
            }
        }
        return result.toString();
    }

    public static String reverseWords2(String s) {

        String[] split = s.trim().split("\\s+");
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = split.length - 1; i >= 0; i--) {
            stringBuilder.append(split[i]);
            if (i != 0) stringBuilder.append(" ");
        }
        return stringBuilder.toString().trim();
    }

    public static void main(String[] args) {
        String info = "   hello world   ";
        String trim = info.trim();
        System.out.println(trim);
    }
}
