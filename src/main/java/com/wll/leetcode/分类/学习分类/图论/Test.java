package com.wll.leetcode.分类.学习分类.图论;

/**
 * @author wuyuele
 * @date 2025/8/1 11:06
 * @description
 *
 * 模版
 */
import java.util.Scanner;

public class Test {

    // 上、左、右、下四个方向
    private static final int[][] DIRECTIONS = {
            {-1, 0}, {0, -1}, {0, 1}, {1, 0}
    };

    public static void main(String[] args) {
        int[][] grid = input();
        if (grid.length == 0 || grid[0].length == 0) return;

        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int islandCount = 0;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {
                // 可选：提前筛选（避免无谓调用）
                if (grid[row][col] == 1 && !visited[row][col]) {
                    islandCount++;
                    dfs(grid, visited, row, col);
                }
            }
        }

        System.out.println(islandCount);
    }

    // DFS with unified early return conditions
    private static void dfs(int[][] grid, boolean[][] visited, int row, int col) {
        // ---- 统一终止条件 ----
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) return;
        if (visited[row][col] || grid[row][col] == 0) return;
        // ---------------------

        visited[row][col] = true;

        for (int[] dir : DIRECTIONS) {
            int nextRow = row + dir[0];
            int nextCol = col + dir[1];
            dfs(grid, visited, nextRow, nextCol);
        }
    }

    // 输入读取函数
    private static int[][] input() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[][] grid = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = scanner.nextInt();
            }
        }
        return grid;
    }
}
