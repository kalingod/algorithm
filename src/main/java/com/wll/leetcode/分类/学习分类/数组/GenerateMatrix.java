package com.wll.leetcode.分类.学习分类.数组;

/**
 * 给定n 生成n的螺旋矩阵
 */
public class GenerateMatrix {
    public static void main(String[] args) {
//        GenerateMatrix generateMatrix = new GenerateMatrix();
//        int[][] ints = generateMatrix.generateMatrix(3);
//        System.out.println(ints);

        int n = 4;
        int i = 0;
        for (; i < n; i++) {
            System.out.println("inner i is:" + i);
        }
        System.out.println("final i is :" + i);
    }

    public int[][] generateMatrix1(int n) {
        int[][] nums = new int[n][n];
        if (n == 1) {
            nums[0][0] = 1;
            return nums;
        }
        int loop = 1;
        int count = 1;
        while (loop <= n / 2) {
            // 顶部行处理，同一行，列下标递增，列下标从loop-1开始，到n-loop-1结束，这里用<不包含n-loop
            for (int topLineIndex = loop - 1; topLineIndex < n - loop; topLineIndex++) {
                nums[loop - 1][topLineIndex] = count++;
            }

            // 右边列处理，同一列，行下标递增，行下标从loop-1开始，到n-loop-1结束，这里用<不包含n-loop
            for (int rightLineIndex = loop - 1; rightLineIndex < n - loop; rightLineIndex++) {
                nums[rightLineIndex][n - loop] = count++;
            }

            // 下部行，同一行，行标：n-loop,列从n-loop开始，到loop，且包含loop，第几圈就是几个
            for (int underLineIndex = n - loop; underLineIndex >= loop; underLineIndex--) {
                nums[n - loop][underLineIndex] = count++;
            }

            // 左边列，同一列，列标：loop-1,列从n-loop开始，到loop，且包含loop，第几圈就是几个
            for (int leftLineIndex = n - loop; leftLineIndex >= loop; leftLineIndex--) {
                nums[leftLineIndex][loop - 1] = count++;
            }
            loop++;
        }
        if (n % 2 == 1) {
            nums[loop - 1][loop - 1] = n * n;
        }
        return nums;
    }

    public int[][] generateMatrix(int n) {
        int[][] result = new int[n][n];
        int loop = 1;
        int count = 1;
        // 因为每次减少头尾两个字符，所以这里总会循环n/2次，但是考虑n为奇数和偶数的不同，这里需要兼容=号
        while (loop <= n / 2) {
            int i = loop - 1;
            int j = loop - 1;
            for (; j < n - loop; j++) {
                result[i][j] = count++;
            }
            for (; i < n - loop; i++) {
                result[i][j] = count++;
            }

            for (; j > loop - 1; j--) {
                result[i][j] = count++;
            }

            for (; i > loop - 1; i--) {
                result[i][j] = count++;
            }
            loop++;
        }
        if ((n & 1) == 1) {
            result[n / 2][n / 2] = count;
        }

        return result;
    }
}
