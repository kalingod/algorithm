package com.wll.leetcode.level.hard.easy.mid;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * N皇后问题，n个皇后在n*n的棋盘上放置，不可同行同列同对角线，给出所有的解决方案
 * <p>
 * 1.n个后，所以一定是一行一个，不然一定会同行有两个
 * <p>
 * 2.从第一行开始尝试，尝试每一行的某个列位置，然后下一行开始尝试，递归向下，不满足条件或者搜索到结果后，会到上一层，尝试下一个可以列的位置，然后下层也继续尝试
 */
public class NQueue {

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result =new ArrayList<>();
        char[][] baord =new char[n][n];

        for (char[] c : baord) {
            Arrays.fill(c, '.');
        }
        backtraing(n,0,baord,result);
        return result;
    }


    public void backtraing(int n, int row, char[][] baord, List<List<String>> result) {
        if (row == n) {
            result.add(Array2List(baord));
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isValid(row, col, n, baord)){
                baord[row][col] = 'Q';
                backtraing(n, row + 1, baord, result);
                baord[row][col] = '.';
            }

        }
    }


    public List Array2List(char[][] chessboard) {
        List<String> list = new ArrayList<>();

        for (char[] c : chessboard) {
            list.add(String.copyValueOf(c));
        }
        return list;
    }


    public boolean isValid(int row, int col, int n, char[][] board) {
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; j--, i--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        for (int i = row - 1, j = col + 1; i >= 0 && j <= n - 1; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }
}


