package com.wll.leetcode.分类.学习分类.字符串;

/**
 * @author wuyuele
 * @date 2025/6/18 16:55
 * @description 不使用额外空间的情况下，原地右旋字符串
 * <p>
 * 字符串的右旋转操作是把字符串尾部的若干个字符转移到字符串的前面。给定一个字符串 s 和一个正整数 k，请编写一个函数，将字符串中的后面 k 个字符移到字符串的前面，实现字符串的右旋转操作。
 * <p>
 * 例如，对于输入字符串 "abcdefg" 和整数 2，函数应该将其转换为 "fgabcde"。
 * <p>
 * 输入：输入共包含两行，第一行为一个正整数 k，代表右旋转的位数。第二行为字符串 s，代表需要旋转的字符串。
 * <p>
 * 输出：输出共一行，为进行了右旋转操作后的字符串。
 */
public class DextrorotationStr {
    public static void main(String[] args) {
        System.out.println(right("abcdefg", 2));
    }


    private static String right(String s, int n) {
        char[] chars = s.toCharArray();
        reverse(chars, 0, chars.length - 1);
        reverse(chars, 0, n - 1);
        reverse(chars, n, chars.length - 1);
        return new String(chars)
                ;
    }

    private static void reverse(char[] chars, int l, int r) {
        while (l < r) {
            char temp = chars[l];
            chars[l++] = chars[r];
            chars[r--] = temp;
        }

    }

}
