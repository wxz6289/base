package org.king;

import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");
        var s = "Hello JAVA";

        System.out.println(s.length());

        int score = 98;
        String level = switch (score / 10) {
            case 10, 9 -> "A";
            case 8, 7 -> "B";
            case 6 -> "C";
            default -> "D";
        };
        System.out.println(level);

        var list = List.of(1, 2, 3, 2);
        for(var l: list) {
               System.out.println(l);
        }

        var result = Stream.of("a", "bb", "ccc").map(String::length)
                .filter(length -> length > 2)
                .toList();
        System.out.println("result = " + result);
                for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}