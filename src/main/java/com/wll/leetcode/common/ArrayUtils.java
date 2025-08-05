package com.wll.leetcode.common;

import java.util.Arrays;

/**
 * @author wuyuele
 * @date 2025/7/15 18:43
 * @description
 */
public class ArrayUtils {
    public static <T> String toString(T[] ts) {
        if (ts == null) return "null";
        if (ts.length == 0) return "[]";

        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < ts.length; i++) {
            sb.append(ts[i]);
            if (i != ts.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }


    public static <T> void print2DArray(T[][] array) {
        for (T[] row : array) {
            System.out.println(Arrays.toString(row));
        }
    }


    public static void printArray(int[] array) {
        System.out.println(Arrays.toString(array));
    }

    public static void print2DArray(int[][] array) {

        for (int[] row : array) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void print2DArray(boolean[][] array) {

        for (boolean[] row : array) {
            System.out.println(Arrays.toString(row));
        }
    }
}
