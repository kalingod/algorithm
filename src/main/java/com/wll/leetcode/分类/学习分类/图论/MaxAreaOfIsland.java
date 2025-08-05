package com.wll.leetcode.分类.学习分类.图论;

/**
 * @author wuyuele
 * @date 2025/8/1 15:17
 * @description 给定一个由 0 和 1 组成的非空二维数组 grid ，用来表示海洋岛屿地图。
 * <p>
 * 一个 岛屿 是由一些相邻的 1 (代表土地) 构成的组合，这里的「相邻」要求两个 1 必须在水平或者竖直方向上相邻。你可以假设 grid 的四个边缘都被 0（代表水）包围着。
 * <p>
 * 找到给定的二维数组中最大的岛屿面积。如果没有岛屿，则返回面积为 0 。
 */

public class MaxAreaOfIsland {
    public static int[][] DIRECTIONS = new int[][]{{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    int area = 0;

    public int maxAreaOfIsland1(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0] == null || grid[0].length == 0) return 0;
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int result = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    area = 1;
                    visited[i][j] = true;
                    dfs(grid, visited, i, j);
                    result = Math.max(area, result);
                }
            }
        }
        return result;
    }

    public void dfs(int[][] grid, boolean[][] visited, int x, int y) {
        for (int[] dir : DIRECTIONS) {
            int nextX = x + dir[0];
            int nextY = y + dir[1];
            if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length) continue;
            if (grid[nextX][nextY] == 0 || visited[nextX][nextY]) continue;
            visited[nextX][nextY] = true;
            area++;
            dfs(grid, visited, nextX, nextY);
        }
    }

    // 就地沉岛法
    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int n = grid.length;
        int m = grid[0].length;
        return 0;
    }
}
