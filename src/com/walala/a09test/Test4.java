package com.walala.a09test;

import java.util.Random;

public class Test4 {
    public static void main(String[] args) {

        //定义一个字符串，打乱里面的内容，并输出打乱后的字符串
        String s = "abcdefg";
        char[] array = s.toCharArray();
        Random r = new Random();
        for (int i = 0; i < array.length; i++) {
            //生成随机索引
            int index = r.nextInt(array.length);
            char temp = array[i];
            array[i] = array[index];
            array[index] = temp;
        }
        String s1 = new String(array);

        System.out.println(s1);
    }
}
