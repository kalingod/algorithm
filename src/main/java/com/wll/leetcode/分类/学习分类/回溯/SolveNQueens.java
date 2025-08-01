package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/4 23:18
 * @description 按照国际象棋的规则，皇后可以攻击与之处在同一行或同一列或同一斜线上的棋子。
 * <p>
 * n 皇后问题 研究的是如何将 n 个皇后放置在 n×n 的棋盘上，并且使皇后彼此之间不能相互攻击。
 * <p>
 * 给你一个整数 n ，返回所有不同的 n 皇后问题 的解决方案。
 * <p>
 * 每一种解法包含一个不同的 n 皇后问题 的棋子放置方案，该方案中 'Q' 和 '.' 分别代表了皇后和空位。
 */
public class SolveNQueens {
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        List<List<String>> res =new ArrayList<>();
        dsf(n,0,board,res);
        return res;
    }

    public void dsf(int n, int r, char[][] board, List<List<String>> res) {
        if (r == n) {
            res.add(print(board));
            return;
        }
        for (int i = 0; i < n; i++) {
            if (check(board,r,i)){
                board[r][i]='Q';
                dsf(n,r+1,board,res);
                board[r][i]='.';
            }
        }
    }

    public boolean check(char[][] board, int r, int c) {
        // 上列
        for (int i=0;i<r;i++){
            if (board[i][c]=='Q') return false;
        }
        // 右上
        for (int j = r -1, i = c + 1; j >=0 && i < board.length; j--, i++) {
            if (board[j][i] == 'Q') return false;
        }
        // 左上
        for (int j = r - 1, i = c - 1; j >= 0 && i >= 0; j--, i--) {
            if (board[j][i] == 'Q') return false;
        }
        return true;
    }

    public List<String> print(char[][] board) {
        List<String> result = new ArrayList<>();
        for (char[] line : board) {
            StringBuffer info = new StringBuffer();
            for (char c : line) {
                info.append(c);
            }
            result.add(info.toString());
        }
        return result;
    }

}


class NQueensOptimized {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) Arrays.fill(board[i], '.');

        boolean[] col = new boolean[n];
        boolean[] diag1 = new boolean[2 * n - 1]; // r + c
        boolean[] diag2 = new boolean[2 * n - 1]; // r - c + n - 1

        dfs(0, n, board, res, col, diag1, diag2);
        return res;
    }

    private void dfs(int r, int n, char[][] board, List<List<String>> res,
                     boolean[] col, boolean[] diag1, boolean[] diag2) {
        if (r == n) {
            res.add(print(board));
            return;
        }

        for (int c = 0; c < n; c++) {
            int d1 = r + c;
            int d2 = r - c + n - 1;
            if (col[c] || diag1[d1] || diag2[d2]) continue;

            board[r][c] = 'Q';
            col[c] = diag1[d1] = diag2[d2] = true;

            dfs(r + 1, n, board, res, col, diag1, diag2);

            board[r][c] = '.';
            col[c] = diag1[d1] = diag2[d2] = false;
        }
    }

    private List<String> print(char[][] board) {
        List<String> res = new ArrayList<>();
        for (char[] row : board) {
            res.add(new String(row));
        }
        return res;
    }
}

