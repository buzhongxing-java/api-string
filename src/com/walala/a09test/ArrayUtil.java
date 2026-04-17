package com.walala.a09test;

public class ArrayUtil {
    private ArrayUtil(){}

    //定义方法，把数组变成字符串进行返回
    public static String arrayToString1(int[] arr){ //static 方法直接类名调用，不需要创建对象，节约内存
        String s = "[";
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                s += arr[i] + "]";
            } else {
                s += arr[i] + ", ";
            }
        }
        return s;
    }

    public static String arrayToString2(int[] arr){
        StringBuilder s = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
               s.append(arr[i]+"]");
            } else {
                s.append(arr[i]+", ");
            }
        }
        return s.toString();
    }
}
