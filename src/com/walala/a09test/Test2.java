package com.walala.a09test;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {

        // 键盘录入字符串，将其反转，要求输入拜拜的时候程序停止运行

        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("请输入字符串：");
            String s = sc.next();
            if(s.equals("拜拜")){
                break;
            }else {
                StringBuilder sb = new StringBuilder(s);
                String s1 = sb.reverse().toString();
                System.out.println(s1);
            }

        }

    }
}
