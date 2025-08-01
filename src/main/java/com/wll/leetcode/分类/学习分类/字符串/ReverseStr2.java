package com.wll.leetcode.分类.学习分类.字符串;

/**
 * 给定一个字符串 s 和一个整数 k，从字符串开头算起，每计数至 2k 个字符，就反转这 2k 字符中的前 k 个字符。
 * <p>
 * 如果剩余字符少于 k 个，则将剩余字符全部反转。
 * 如果剩余字符小于 2k 但大于或等于 k 个，则反转前 k 个字符，其余字符保持原样。
 */
public class ReverseStr2 {
    public String reverseStr(String s, int k) {
        int length = s.length();

        char[] str = s.toCharArray();

        // 这里计算要反转的这部分边界，可能会计算过界了，真实的边界是 i+k-1,length-1
        for (int i = 0; i < length; i += 2 * k) {
            int end = Math.min(i + k - 1, length - 1);
            reverse(str,i,end);
        }
        return new String(str);
    }

    public void reverse(char[] source, int left, int right) {
        while (left < right) {
            char temp = source[left];
            source[left] = source[right];
            source[right] = temp;
            left++;
            right--;
        }
    }

}
