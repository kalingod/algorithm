package com.wll.leetcode.分类.学习分类.动态规划;

/**
 * @author wuyuele
 * @date 2025/7/21 18:37
 * @description
 */

import java.util.ArrayList;
import java.util.List;

public class CombinationSum4Trace {

    public static void main(String[] args) {
        int[] nums = {1, 2};
        int target = 3;

        System.out.println("=== 排列数：外层 j，内层 coin ===");
        List<List<Integer>> perm = allPerm(nums, target);
        perm.forEach(System.out::println);
        System.out.printf("共 %d 条%n%n", perm.size());

        System.out.println("=== 组合数：外层 coin，内层 j ===");
        List<List<Integer>> comb = allComb(nums, target);
        comb.forEach(System.out::println);
        System.out.printf("共 %d 条%n", comb.size());
    }

    /** 完全背包「排列」——外层容量 */
    static List<List<Integer>> allPerm(int[] nums, int target) {
        List<List<Integer>>[] paths = new ArrayList[target + 1];
        for (int j = 0; j <= target; j++) paths[j] = new ArrayList<>();
        paths[0].add(new ArrayList<>());           // 空序列

        for (int j = 1; j <= target; j++) {
            for (int coin : nums) {
                if (j < coin) continue;
                for (List<Integer> seq : paths[j - coin]) {
                    List<Integer> ns = new ArrayList<>(seq);
                    ns.add(coin);                  // coin 加在「末尾」
                    paths[j].add(ns);
                }
            }
        }
        return paths[target];
    }

    /** 完全背包「组合」——外层硬币 */
    static List<List<Integer>> allComb(int[] nums, int target) {
        List<List<Integer>>[] paths = new ArrayList[target + 1];
        for (int j = 0; j <= target; j++) paths[j] = new ArrayList<>();
        paths[0].add(new ArrayList<>());

        for (int coin : nums) {                    // 先确定「当前硬币」
            for (int j = coin; j <= target; j++) {
                for (List<Integer> seq : paths[j - coin]) {
                    List<Integer> ns = new ArrayList<>(seq);
                    ns.add(coin);                  // coin 必然排在「同类 coin」的后面
                    paths[j].add(ns);
                }
            }
        }
        return paths[target];
    }


}
