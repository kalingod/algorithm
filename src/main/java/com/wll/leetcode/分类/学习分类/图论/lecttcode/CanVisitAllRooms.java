package com.wll.leetcode.分类.学习分类.图论.lecttcode;

import java.util.List;

/**
 * @author wuyuele
 * @date 2025/8/5 11:48
 * @description
 *
 */
public class CanVisitAllRooms {
    public int visitedSize = 0;
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited =new boolean[n];
        dfs(rooms,visited,0);
        return visitedSize==n;
    }
    public void dfs(List<List<Integer>> rooms,boolean[] visited,int x) {
        if (visited[x]) return;
        visited[x] = true;
        visitedSize++;
        List<Integer> nears = rooms.get(x);
        for (int next : nears){
            dfs(rooms,visited,next);
        }
    }
}
