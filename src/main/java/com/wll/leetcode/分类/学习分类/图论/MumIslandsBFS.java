package com.wll.leetcode.分类.学习分类.图论;


/**
 * @author wuyuele
 * @date 2025/8/1 14:47
 * @description 岛屿数量广度搜索算法
 */


import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;
public class MumIslandsBFS {

    private static final int[][] DIRECTIONS = new int[][]{{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public static void main(String[] args) {
        int[][] grid = readGrid();
        int isLandCnt = 0;
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    isLandCnt++;
                    visited[i][j] = true;
                    bfs(grid,visited,i,j);
                }
            }
        }
        System.out.println(isLandCnt);
    }

    public int numIslands(char[][] grid) {
        int isLandCnt = 0;
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    isLandCnt++;
                    visited[i][j] = true;
                    bfs(grid,visited,i,j);
                }
            }
        }
        return isLandCnt;
    }

    public static void bfs(char[][] grid, boolean[][] visited, int x, int y) {
        Queue<int[]> que = new ArrayDeque<>();
        que.add(new int[]{x, y});
        visited[x][y] = true;
        while (!que.isEmpty()) {
            int[] v = que.poll();
            for (int[] dir : DIRECTIONS) {
                int nextX = v[0] + dir[0];
                int nextY = v[1] + dir[1];
                if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length) continue;
                if (grid[nextX][nextY] == '0' || visited[nextX][nextY]) continue;
                visited[nextX][nextY] = true;
                que.add(new int[]{nextX, nextY});
            }
        }
    }

    public static void bfs(int[][] grid, boolean[][] visited, int x, int y) {
        Queue<int[]> que = new ArrayDeque<>();
        que.add(new int[]{x, y});
        visited[x][y] = true;
        while (!que.isEmpty()) {
            int[] v = que.poll();
            for (int[] dir : DIRECTIONS) {
                int nextX = v[0] + dir[0];
                int nextY = v[1] + dir[1];
                if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length) continue;
                if (grid[nextX][nextY] == 0 || visited[nextX][nextY]) continue;
                visited[nextX][nextY] = true;
                que.add(new int[]{nextX, nextY});
            }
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
