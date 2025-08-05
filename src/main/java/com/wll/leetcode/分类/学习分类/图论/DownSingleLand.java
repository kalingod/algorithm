package com.wll.leetcode.分类.学习分类.图论;


/**
 * @author wuyuele
 * @date 2025/8/1 16:13
 * @description 下沉孤岛
 */

import java.util.Scanner;

public class DownSingleLand {
    public static int[][] DIRECTIONS = new int[][]{{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    public static final int PROTECTED = -1;

    public static int[][] readGrid() {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int m = scan.nextInt();
        int[][] grid = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = scan.nextInt();
            }
        }
        return grid;
    }

    public static void main(String[] args) {
        int[][] grid = readGrid();
        int n = grid.length;
        int m = grid[0].length;

        for (int i = 0; i < m; i++) {
            if (grid[0][i] == 1) {
                dfs(grid, 0, i);
            }
            if (grid[n - 1][i] == 1) {
                dfs(grid, n - 1, i);
            }
        }

        for (int i = 1; i < n - 1; i++) {
            if (grid[i][0] == 1) {
                dfs(grid, i, 0);
            }
            if (grid[i][m - 1] == 1) {
                dfs(grid, i, m - 1);
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = grid[i][j] == PROTECTED ? 1 : 0;
            }
        }
        printGrid(grid);
    }

    public static void printGrid(int[][] grid) {
        for (int[] row : grid) {
            StringBuilder info = new StringBuilder();
            for (int n : row) {
                info.append(n).append(" ");
            }
            System.out.println(info.toString());
        }
    }

    public static void dfs(int[][] grid, int x, int y) {
        grid[x][y] = PROTECTED;
        for (int[] dir : DIRECTIONS) {
            int nextX = x + dir[0];
            int nextY = y + dir[1];
            if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length) continue;
            // 被保护或者海继续
            if (grid[nextX][nextY] == PROTECTED || grid[nextX][nextY] == 0) continue;
            dfs(grid, nextX, nextY);
        }
    }
}
