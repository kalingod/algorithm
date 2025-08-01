package com.wll.leetcode.分类.学习分类.动态规划;

import java.lang.reflect.Method;
import java.util.Arrays;

/**
 * @author wuyuele
 * @date 2025/7/15 20:23
 * @description TODO: 简要说明该类的作用
 */
public class Base {
    public static void main(String[] args) {
        System.out.println("123");

    }

    public Method getExcuteFirstMethod(){
        Method[] methods = this.getClass().getMethods();
        System.out.println(Arrays.toString(methods));
        return null;
    }
}
