package com.wll.leetcode.分类.学习分类.图论.ACM;


/**
 * @author wuyuele
 * @date 2025/8/5 11:14
 * @description 给定一个有向图，包含 N 个节点，节点编号分别为 1，2，...，N。现从 1 号节点开始，如果可以从 1 号节点的边可以到达任何节点，则输出 1，否则输出 -1。
 */


import java.util.*;

public class GraphReachability {

    public static void main(String[] args) {
        Graph graph = readGraph();
        boolean[] visited = new boolean[graph.n+1];
        dfs(graph, visited, 1);
        int flag = 1;
        for (int i=1;i<visited.length;i++) {
            if (!visited[i]) {
                flag = -1;
                break;
            }
        }
        System.out.println(flag);
    }

    public static void dfs(Graph graph, Set<Integer> visited, int x) {
        if (visited.contains(x)) return;
        visited.add(x);
        List<Integer> edges = graph.nearTable.get(x);
        for (int n : edges) {
            dfs(graph, visited, n);
        }
    }


    /**
     * 无重复数字作为输入：visited 可以使用boolean
     *
     * @param graph
     * @param visited
     * @param x
     */
    public static void dfs(Graph graph, boolean[] visited, int x) {
        if (visited[x]) return;
        visited[x] = true;
        List<Integer> edges = graph.nearTable.get(x);
        for (int n : edges) {
            dfs(graph, visited, n);
        }
    }

    // 图是一个二元组
    public static Graph readGraph() {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int m = scan.nextInt();
        List<List<Integer>> nearTable = new ArrayList<>(n + 1);

        for (int i = 0; i <= n; i++) {
            nearTable.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int s = scan.nextInt();
            int e = scan.nextInt();
            nearTable.get(s).add(e);

        }
        return new Graph(n, nearTable);
    }

    static class Graph {
        public int n;
        public List<List<Integer>> nearTable;

        public Graph(int n, List<List<Integer>> nearTable) {
            this.n = n;
            this.nearTable = nearTable;
        }
    }
}
