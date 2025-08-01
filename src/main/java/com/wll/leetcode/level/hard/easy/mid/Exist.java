package com.wll.leetcode.level.hard.easy.mid;

public class Exist {

    public static void main(String[] args) {

    }


    int row;
    int col;
    boolean[][] visited;

    public boolean exist(char[][] board, String word) {
        row = board.length;
        col = board[0].length;

        // 为什么这里的visited是全局的？每一轮的搜索都是共用的一个？
        // 会不会覆盖？不会因为这里的所有的回溯都会将尝试过的变为false
        visited = new boolean[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (board[i][j] == word.charAt(0) && backtrack(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean backtrack(char[][] board,String word, int i, int j, int index) {
        if (index == word.length()) {
            return true;
        }

        // 为什么加上 visited[i][j]？这里是指处理过了，回头处理的，所以这里认为是处理重复了
        // 例如，向下搜索满足条件，然后从这个节点再回头搜索，就是重复搜索，这里的
        if (i < 0 || i >= row || j < 0 || j >= col || visited[i][j] || board[i][j] != word.charAt(index)) {
            return false;
        }

        visited[i][j] = true;
        // 尝试上下左右，这里的顺序是随便的，但是真的深入模拟递归的过程，递归中多次调用，就是超不同方向尝试
        // 下面的顺序，先下一行同一列，所以优先搜索的方向就是向下，只要某个节点满足条件，就先尝试向下
        boolean found = backtrack(board, word, i + 1, j, index + 1)
                || backtrack(board, word, i - 1, j, index + 1)
                || backtrack(board, word, i, j + 1, index + 1)
                || backtrack(board, word, i, j - 1, index + 1);
        // 回溯回去，这里回溯只是尝试相邻的下一个节点，这也算回溯？
        visited[i][j] = false;
        return found;
    }
}
