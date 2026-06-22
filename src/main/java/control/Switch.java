package control;

import java.util.Random;

public class Switch {
    static void testSwitch() {
        Random r = new Random(46);
        for(int i = 0; i < 100; i++) {
            int c = r.nextInt(26) + 'a';
            System.out.println("random: " + (char)c + " > " + c);
            switch(c) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    System.out.println("vowel: " + c);
                    break;
                case 'y':
                case 'w':
                    System.out.println("Sometimes a vowel: " + c);
                    break;
                default:
                    System.out.println("consonant: " + c);
            }
        }
    }
    public static void main(String[] args) {
//        testSwitch();
//        modelSwitch();
        modelSwitchYield(2, 2029);
    }

    static void modelSwitch() {
        int score = 98;
        String level = switch (score / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            default -> "F";
        };
        System.out.println("Score: " + score + ", Level: " + level);
    }

    static void modelSwitchYield(int month, int year) {
        int days = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                boolean leapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                yield leapYear ? 29 : 28;
            }
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
        System.out.println("Month: " + month + ", Year: " + year + ", Days: " + days);
    }
}
