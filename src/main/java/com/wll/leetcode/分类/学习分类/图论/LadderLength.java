package com.wll.leetcode.分类.学习分类.图论;

import java.util.*;

/**
 * @author wuyuele
 * @date 2025/8/4 16:55
 * @description 在字典（单词列表） wordList 中，从单词 beginWord 和 endWord 的 转换序列 是一个按下述规格形成的序列：
 * <p>
 * 序列中第一个单词是 beginWord 。
 * 序列中最后一个单词是 endWord 。
 * 每次转换只能改变一个字母。
 * 转换过程中的中间单词必须是字典 wordList 中的单词。
 * 给定两个长度相同但内容不同的单词 beginWord 和 endWord 和一个字典 wordList ，找到从 beginWord 到 endWord 的 最短转换序列 中的 单词数目 。如果不存在这样的转换序列，返回 0。
 * <p>
 * 思路，从出发节点开始，每次变异一个字母，然后看是否在wordList 范围内，如果变异后在wordList而且未被访问则需要加入本层的广搜
 * <p>
 * 需要一个Set<String>判断是否在范围内,另一个set记录谁被访问过
 * <p>
 * 然后是通用的广搜的逻辑
 */
public class LadderLength {
    /**
     * 第一个版本
     * <p>
     * 可以优化的点：
     * 1.不要频繁创建字符串，使用数组操作字符，逐步替换每一个字符进行对比，这里注意，每次替换完后需要恢复原字符
     * 2.26个字母的循环写法有更优雅的写法如下
     * <p>
     * for(char c='a';c<='z';c++){
     * <p>
     * }
     *
     * @param beginWord
     * @param endWord
     * @param wordList
     * @return
     */
    public int ladderLength1(String beginWord, String endWord, List<String> wordList) {
        if (wordList == null ||
                wordList.isEmpty() ||
                !wordList.contains(endWord) ||
                beginWord.length() != endWord.length()) return 0;

        int count = 1;
        Set<String> words = new HashSet<>(wordList);
        Set<String> visited = new HashSet<>();
        Deque<String> que = new LinkedList<>();
        que.offer(beginWord);
        visited.add(beginWord);
        while (!que.isEmpty()) {
            int size = que.size();
            while (size > 0) {
                String old = que.poll();
                size--;
                for (int i = 0; i < old.length(); i++) {
                    for (int j = 0; j < 26; j++) {
                        StringBuilder e = new StringBuilder(old);
                        e.setCharAt(i, (char) ('a' + j));
                        String newWord = e.toString();
                        if (newWord.equals(endWord)) return count + 1;
                        if (words.contains(newWord) && !visited.contains(newWord)) {
                            que.offer(newWord);
                            visited.add(newWord);
                        }
                    }
                }
            }
            count++;
        }
        return 0;
    }


    /**
     * 优化版本1
     *
     * @param beginWord
     * @param endWord
     * @param wordList
     * @return
     */
    public int ladderLength2(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) return 0;
        Set<String> visited = new HashSet<>();
        Set<String> dict = new HashSet<>(wordList);
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        visited.add(beginWord);
        int step = 1;
        while (!q.isEmpty()) {
            for (int k = q.size(); k > 0; k--) {
                char[] chars = q.poll().toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char old = chars[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == old) continue;
                        chars[i] = c;
                        String newWord = new String(chars);
                        if (newWord.equals(endWord)) return step + 1;
                        if (dict.contains(newWord) && !visited.contains(newWord)) {
                            q.offer(newWord);
                            visited.add(newWord);
                        }
                    }
                    chars[i] = old;
                }
            }
            step++;
        }
        return 0;
    }

    /**
     * 双向BFS
     *
     * @param beginWord
     * @param endWord
     * @param wordList
     * @return
     */
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) return 0;
        Set<String> dict = new HashSet<>(wordList);
        Set<String> visited = new HashSet<>();
        Queue<String> start = new LinkedList<>();
        Queue<String> end = new LinkedList<>();

        start.add(beginWord);
        visited.add(beginWord);
        end.add(endWord);
        visited.add(endWord);

        int step = 1;
        while (!start.isEmpty() && !end.isEmpty()) {
            // 从小的一方搜索
            if (start.size() > end.size()) {
                Queue<String> tem = start;
                start = end;
                end = tem;
            }

            // jia
            for (int k = start.size(); k > 0; k--) {
                char[] word = start.poll().toCharArray();
                for (int i = 0; i < word.length; i++) {
                    char old = word[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == old) continue;
                        word[i] = c;
                        String next = new String(word);
                        if (end.contains(next)) return step + 1;
                        if (dict.contains(next) && !visited.contains(next)) {
                            start.offer(next);
                            visited.add(next);
                        }
                    }
                    word[i] = old;
                }
            }
            step++;
        }
        return 0;
    }
}
