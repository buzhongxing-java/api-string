package com.walala.a09test;

public class Test1 {
    public static void main(String[] args) {

        // 将数组{1，2，3}输出为[1, 2, 3]
        int[] arr = {1, 2, 3};
        String s = ArrayUtil.arrayToString2(arr);
        System.out.println(s);
    }
}
