package h3;

import java.util.Arrays;

public class H3_main {
    public static void main(String[] args) {
        int[][] einheiten = {
                {
                        50000,
                        20000,
                        10000,
                        5000,
                        2000,
                        1000,
                        500,
                        200,
                        100,
                        50,
                        20,
                        10,
                        5,
                        2,
                        1
                },
                new int[15]
        };
        int input = 6279;
        System.out.println("Initial Input: " + input);
        for (int i = 0; i < einheiten[0].length; i++) {
            int unit = einheiten[0][i];
            einheiten[1][i] = input / unit;
            input %= unit;
        }
        System.out.println(Arrays.toString(einheiten[0]));
        System.out.println(Arrays.toString(einheiten[1]));
    }
}