package com.wll.leetcode.分类.学习分类.图论;

import java.util.Scanner;
public class MumIslands {

    public static int[][] direction = new int[][]{{0, -1}, {-1, 0}, {0, 1}, {1, 0}};

    public static void main(String[] args) {
        int[][] graph = input();
        if (graph.length == 0 || graph[0] == null || graph[0].length == 0) return;
        int n = graph.length;
        int m = graph[0].length;
        boolean[][] visited = new boolean[n][m];
        int result = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (graph[i][j] == 1 && !visited[i][j]) {
                    result++;
                    dfs(graph,visited,i,j);
                }
            }
        }
        System.out.println(result);
    }

    public static void dfs(int[][] graph, boolean[][] visited, int x, int y) {
        if (graph[x][y] == 0 || visited[x][y]) return;
        visited[x][y] = true;
        for (int i = 0; i < 4; i++) {
            int nextX = x + direction[i][0];
            int nextY = y + direction[i][1];
            if (!isInGraph(graph,nextX,nextY)) continue;
            dfs(graph,visited,nextX,nextY);
        }
    }

    public static boolean isInGraph(int[][] graph,int x, int y){
        if (graph==null || graph.length==0||graph[0]==null||graph[0].length==0) return false;
        return x>=0 && x<graph.length && y>=0 & y<graph[0].length;
    }

    public static int[][] input() {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int[][] graph = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                graph[i][j] = in.nextInt();
            }
        }
        return graph;
    }
}
