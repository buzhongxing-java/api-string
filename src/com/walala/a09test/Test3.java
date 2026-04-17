package com.walala.a09test;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        // 输入任意字符串，请按长度为8拆分每个字符串并输出，拆分后的字符串长度为8，不足8个字符的，用0填充。

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入字符串：");
        String s = sc.next();
        if (s.length() % 8 != 0) {
            s += "00000000".substring(0,8 - s.length() % 8);
        }
        for (int i = 0; i < s.length(); i += 8) {
            System.out.println(s.substring(i, i + 8));
        }
    }
}
