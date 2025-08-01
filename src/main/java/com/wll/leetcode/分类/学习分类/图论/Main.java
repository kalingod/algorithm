package com.wll.leetcode.分类.学习分类.图论;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[][] graph = new int[n + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            int s = scanner.nextInt();
            int e = scanner.nextInt();
            graph[s][e] = 1;
        }
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        path.add(1);
        dfs(path,result,graph,1,n);
        printResult(result);
    }
    public static void printResult(List<List<Integer>> result){
        if (result.isEmpty()){
            System.out.println(-1);
            return;
        }
        for (List<Integer> path:result){
            StringBuilder info = new StringBuilder();
            for (int n:path){
                if (info.length()==0){
                    info.append(n);
                } else {
                   info.append(" ").append(n);
                }
            }
            System.out.println(info.toString());
        }

    }

    public static void dfs(List<Integer> path, List<List<Integer>> result, int[][] graph, int x, int n) {
        if (x == n) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 1; i <= n; i++) {
            if (graph[x][i] == 1) {
                path.add(i);
                dfs(path, result, graph, i, n);
                path.remove(path.size() - 1);
            }
        }
    }

}
