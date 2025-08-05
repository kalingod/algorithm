package com.wll.leetcode.分类.学习分类.图论;

/**
 * @author wuyuele
 * @date 2025/8/4 16:28
 * @description 给定一个 row x col 的二维网格地图 grid ，其中：grid[i][j] = 1 表示陆地， grid[i][j] = 0 表示水域。
 * <p>
 * 网格中的格子 水平和垂直 方向相连（对角线方向不相连）。整个网格被水完全包围，但其中恰好有一个岛屿（或者说，一个或多个表示陆地的格子相连组成的岛屿）。
 * <p>
 * 岛屿中没有“湖”（“湖” 指水域在岛屿内部且不和岛屿周围的水相连）。格子是边长为 1 的正方形。网格为长方形，且宽度和高度均不超过 100 。计算这个岛屿的周长。
 */
public class IslandPerimeter {
    public static int[][] DIRS = new int[][]{{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    public int islandPerimeter(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int n = grid.length, m = grid[0].length;
        int per = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j]==0) continue;
                for (int[] dir : DIRS) {
                    int nearX = i + dir[0];
                    int nearY = j + dir[1];
                    per += (nearX<0||nearX>=n||nearY<0||nearY>=m ||grid[nearX][nearY]==0) ? 1:0;
                }
            }
        }
        return per;
    }
}
