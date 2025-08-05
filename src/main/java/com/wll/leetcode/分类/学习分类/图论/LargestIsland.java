package com.wll.leetcode.分类.学习分类.图论;


import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * @author wuyuele
 * @date 2025/8/4 14:27
 * @description
 */
public class LargestIsland {

    public static int[][] DIRS = new int[][]{{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    public static int count = 0;


    public static int largestIsland(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        // 先做标记

        int n = grid.length, m = grid[0].length;
        if (n == 1 && m == 1) return 1;
        int[] landArea = new int[m * n];
        int mark = 0;
        boolean[][] visited = new boolean[n][m];
        boolean allAland = true;
        boolean allSea = true;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    allAland = false;
                } else {
                    allSea = false;
                }
                if (grid[i][j] == 1 && !visited[i][j]) {
                    count = 0;
                    mark++;
                    dfs(grid, visited, mark, i, j);
                    landArea[mark] = count;
                }
            }
        }

        if (allAland) return n * m;
        if (allSea) return 1;
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                Set<Integer>visitedLan =new HashSet<>();
                if (grid[i][j] == 1) continue;
                int s = 1;
                for (int[] dir : DIRS) {
                    int nearX = i + dir[0];
                    int nearY = j + dir[1];
                    if (nearX < 0 || nearX >= n || nearY < 0 || nearY >= m) continue;
                    if (visitedLan.contains(grid[nearX][nearY]) || grid[nearX][nearY] == 0) continue;
                    visitedLan.add(grid[nearX][nearY]);
                    s += landArea[grid[nearX][nearY]];
                    maxArea = Math.max(maxArea, s);
                }
            }
        }
        return maxArea;
    }

    public static void dfs(int[][] grid, boolean[][] visited, int mark, int x, int y) {
        if (visited[x][y]) return;
        visited[x][y] = true;
        grid[x][y] = mark;
        count++;
        for (int[] dir : DIRS) {
            int nextX = x + dir[0];
            int nextY = y + dir[1];
            if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length) continue;
            if (grid[nextX][nextY] == 0) continue;
            dfs(grid, visited, mark, nextX, nextY);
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

    public static void main(String[] args) {
        int[][] grid = readGrid();
        int result = largestIsland(grid);
        System.out.println(result);
    }

}
