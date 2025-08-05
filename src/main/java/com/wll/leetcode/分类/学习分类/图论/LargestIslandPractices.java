package com.wll.leetcode.分类.学习分类.图论;

import com.wll.leetcode.common.ArrayUtils;

import java.util.*;

/**
 * @author wuyuele
 * @date 2025/8/4 15:32
 * @description 最大人工岛面积最大值
 */
public class LargestIslandPractices {

    public static int[][] DIRS = new int[][]{{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    public static int count = 0;

    public int largestIsland(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        Map<Integer, Integer> land = new HashMap<>();
        int mark = 0;
        boolean allLand = true;
        boolean allSea = true;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    allLand = false;
                }else {
                    allSea =false;
                }
                if (grid[i][j] == 1 && !visited[i][j]) {
                    mark++;
                    count = 0;
                    dfs(grid, visited, i, j, mark);
                    land.put(mark, count);
                }
            }
        }

        if (allLand) return n * m;
        if (allSea) return 1;
        int max = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    int s = 1;
                    Set<Integer> vis = new HashSet<>();
                    for (int[] dir : DIRS) {
                        int nx = i + dir[0];
                        int ny = j + dir[1];
                        if (nx < 0 || nx >= n || ny < 0 || ny >= m) continue;
                        if (grid[nx][ny] == 0) continue;
                        int curMark = grid[nx][ny];
                        if (vis.contains(curMark)) continue;
                        vis.add(curMark);
                        s += land.get(curMark);
                        max = Math.max(s, max);
                    }
                }

            }
        }
        return max;
    }

    public void dfs(int[][] grid, boolean[][] visited, int x, int y, int mark) {
        if (!valid(grid, visited, x, y)) return;
        visited[x][y] = true;
        grid[x][y] = mark;
        count++;
        for (int[] dir : DIRS) {
            int nextX = x + dir[0];
            int nextY = y + dir[1];
            dfs(grid, visited, nextX, nextY, mark);
        }
    }

    public boolean valid(int[][] grid, boolean[][] visited, int x, int y) {
        return (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length && grid[x][y] == 1 && !visited[x][y]);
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

    public static void main(String[] args) {
        int[][] grid = readGrid();
        int result = new LargestIslandPractices().largestIsland(grid);
        System.out.println(result);
    }

}
