package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
        int n = 299;
        int digits = 0;

        String stringN = String.valueOf(n);
        digits = stringN.length();
        int[] a = new int[9];

        for (int i = 0; i < digits; i++) {
            char digitChar = stringN.charAt(i);
            a[9 - digits + i] = Character.getNumericValue(digitChar);
        }

        System.out.println("Digits: " + digits);
        System.out.println("Array: " + Arrays.toString(a));
    }
}

