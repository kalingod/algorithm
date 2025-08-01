package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/4 17:17
 * @description 有效 IP 地址 正好由四个整数（每个整数位于 0 到 255 之间组成，且不能含有前导 0），整数之间用 '.' 分隔。
 * <p>
 * 例如："0.1.2.201" 和 "192.168.1.1" 是 有效 IP 地址，但是 "0.011.255.245"、"192.168.1.312" 和 "192.168@1.1" 是 无效 IP 地址。
 * 给定一个只包含数字的字符串 s ，用以表示一个 IP 地址，返回所有可能的有效 IP 地址，这些地址可以通过在 s 中插入 '.' 来形成。你 不能 重新排序或删除 s 中的任何数字。你可以按 任何 顺序返回答案。
 */
public class RestoreIpAddresses {
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        dsf(s, 0, 0, new ArrayList<>(), res);
        return res;
    }

    public void dsf(String s, int idx, int sum, List<String> path, List<String> res) {
        if (sum == 4) {
            if (idx == s.length()) {
                res.add(String.join(".", path));
            }
            return;
        }
        for (int i = idx; i < s.length(); i++) {
            if (!check(s, idx, i)) break;
            path.add(s.substring(idx, i + 1));
            sum++;
            dsf(s, i + 1, sum, path, res);
            sum--;
            path.remove(path.size() - 1);
        }
    }

    public boolean check(String s, int l, int r) {
        if (s.charAt(l) == '0' && l != r) return false;
        int num = 0;
        for (int i = l; i <= r; i++) {
            num = num * 10 + s.charAt(i) - '0';
            if (num > 255) return false;
        }
        return true;
    }


    public void dsfAd(String s, int idx, int seg, List<String> path, List<String> res) {

        if (seg == 4) {
            if (idx == s.length()) {
                res.add(String.join(".", path));
            }
            return;
        }
        int num = 0;
        for (int i = idx; i < s.length() && i - idx < 3; i++) {
            num = num * 10 + s.charAt(i) - '0';
            if (s.charAt(i) == '0' && i != idx) break;
            if (num > 255) break;
            path.add(s.substring(idx, i + 1));
            dsf(s, i + 1, seg + 1, path, res);
            path.remove(path.size() - 1);
        }
    }
}