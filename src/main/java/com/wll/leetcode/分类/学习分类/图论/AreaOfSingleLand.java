package com.wll.leetcode.分类.学习分类.图论;

import java.util.Scanner;

public class AreaOfSingleLand {
    public static int[][] DIRECTIONS = new int[][]{{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public static void main(String[] args) {
        int[][] grid = readGrid();
        if (grid.length == 0 || grid[0].length == 0) return;
        int n = grid.length;
        int m = grid[0].length;
        // 上
        for (int i = 0; i < m; i++) {
            if (grid[0][i]==0) continue;
            dfs(grid, 0, i);
        }
        // 下
        for (int i = 0; i < m; i++) {
            if (grid[n-1][i]==0) continue;
            dfs(grid, n-1, i);
        }
        // 右
        for (int i = 1; i < n - 1; i++) {
            if (grid[i][0]==0) continue;
            dfs(grid, i, 0);
        }
        // 左
        for (int i = 1; i < n - 1; i++) {
            if (grid[i][m-1]==0) continue;
            dfs(grid, i, m - 1);
        }
        int area = 0;
        for (int[] row : grid) {
            for (int v : row) {
                area += v;
            }
        }
        System.out.println(area);
    }

    public static void dfs(int[][] grid, int x, int y) {
        // 沉陆
        grid[x][y] = 0;
        for (int[] dir : DIRECTIONS) {
            int nextX = x + dir[0];
            int nextY = y + dir[1];
            if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length) continue;
            if (grid[nextX][nextY] == 0) continue;
            dfs(grid, nextX, nextY);
        }
    }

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
}
