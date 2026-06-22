package control;

import java.util.Random;
import java.util.Iterator;

public class ForIn {
    public static void forInFloat() {
        Random rand = new Random(47);
        float[] f = new float[10];
        for(int i = 0; i < f.length; i++) {
            f[i] = rand.nextFloat();
        }

        for(float x : f) {
            System.out.println(x);
        }
    }

    public static void forInChar() {
        char[] c = "Hello World".toCharArray();
        for(char x : c) {
            System.out.print(x + " ");
        }
    }

    public static void forInRange() {

        for(int x : range(10)) {
            System.out.println(x);
        }

        for(int x : range(10, 15)) {
            System.out.println(x);
        }

        for(int x : range(20, 30, 2)) {
            System.out.println(x);
        }
    }

    // range(n) - 从0到n-1
    public static Iterable<Integer> range(int n) {
        return range(0, n, 1);
    }

    // range(start, end) - 从start到end-1，步长为1
    public static Iterable<Integer> range(int start, int end) {
        return range(start, end, 1);
    }

    // range(start, end, step) - 从start到end，步长为step
    public static Iterable<Integer> range(int start, int end, int step) {
        if (step == 0) {
            throw new IllegalArgumentException("Step cannot be zero");
        }
        
        return new Iterable<Integer>() {
            @Override
            public Iterator<Integer> iterator() {
                return new Iterator<Integer>() {
                    private int current = start;
                    
                    @Override
                    public boolean hasNext() {
                        return step > 0 ? current < end : current > end;
                    }
                    
                    @Override
                    public Integer next() {
                        int value = current;
                        current += step;
                        return value;
                    }
                };
            }
        };
    }

    public static void whileBreak() {
        int i = 0;
        while(true) {
            i++;
            int j = i * 27;
            if(j == 1269) break;
            if(i % 10 != 0 ) continue;
            System.out.println(i + " ");
        }
    }

    public static void forInBreakContinue() {
        for(int i: range(100)) {
            if(i == 74) break;
            if(i % 9 != 0) continue;
            System.out.println(i + " ");
        }
    }


    public static void main(String[] args) {
//        forInFloat();
//        forInChar();
//          forInRange();
//        whileBreak();
//        forInBreakContinue();
        outer:
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (j == 1) continue outer;
                System.out.println(i + "," + j);
            }
        }
    }
}
