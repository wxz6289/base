package org.king;

import java.util.Arrays;
import java.util.Scanner;

public class LearnArray {
    void learnArray() {
        int[] a = {1, 2, 3, 4, 5};
        for (int j : a) {
            System.out.println(j);
        }
        double[] b = {1.1, 2.2, 3.3, 4.4, 5.5};
        for (double j : b) {
            System.out.println(j);
        }

        String[] c = {"1", "2", "3", "4", "5"};
        for (String j : c) {
            System.out.println(j);
        }
    }

    void inputArray() {
        int[] a = new int[5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < a.length; i++) {
            System.out.println("请输入第" + (i + 1) + "个数字：");
           a[i] = sc.nextInt();
        }
        System.out.println("输入的数组是：");
        for (int j : a) {
            System.out.println(j);
        }
    }

    public static int sum(int... values) {
        return Arrays.stream(values).sum();
    }
    public static void main(String[] args) {
        LearnArray la = new LearnArray();
//        la.learnArray();
//        la.inputArray();
        System.out.println(sum(1, 2, 3, 4, 5));
        System.out.println(sum(new int[]{3, 4, 5}));
    }
}
