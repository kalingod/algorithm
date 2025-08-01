package com.wll.leetcode.分类.学习分类.图论;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/8/1 09:16
 * @description 给你一个有 n 个节点的 有向无环图（DAG），请你找出从节点 0 到节点 n-1 的所有路径并输出（不要求按特定顺序）
 * <p>
 * graph[i] 是一个从节点 i 可以访问的所有节点的列表（即从节点 i 到节点 graph[i][j]存在一条有向边）。
 */
public class AllPathsSourceTarget {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<Integer> path = new ArrayList<>();
        path.add(0);
        List<List<Integer>> result = new ArrayList<>();
        dfs(path, result, graph, 0, graph.length - 1);
        return result;
    }

    public void dfs(List<Integer> path, List<List<Integer>> result, int[][] graph, int x, int target) {
        if (x == target) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int next : graph[x]) {
            path.add(next);
            dfs(path, result, graph, next, target);
            path.remove(path.size() - 1);
        }
    }
}
