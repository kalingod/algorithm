package com.wll.leetcode.分类.学习分类.图论;


/**
 * @author wuyuele
 * @date 2025/8/1 11:18
 * @description 岛屿数量2，另一种实现方式
 */


import java.util.Scanner;

public class MumIslands2 {
    public static int[][] DIRECTIONS = new int[][]{{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public static void main(String[] args) {
        int[][] grid = readGrid();
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int landCnt = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    landCnt++;
                    visited[i][j] = true;
                    dfs(grid, visited, i, j);
                }
            }
        }
        System.out.println(landCnt);
    }

    public static void dfs(int[][] grid, boolean[][] visited, int x, int y) {
        for (int[] dir : DIRECTIONS) {
            int nextX = x + dir[0];
            int nextY = y + dir[1];
            if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length) continue;
            if (!(grid[nextX][nextY] == 1) || visited[nextX][nextY]) continue;
            visited[nextX][nextY] = true;
            dfs(grid, visited, nextX, nextY);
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
