package it.24048.ClassNames;

public class DivisorMultipleClass {

    public static DivisorMultipleClass obj = new DivisorMultipleClass();

    public void gcdLcm(int a, int b) {
        int x = a, y = b;

        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }

        int gcd = a;
        int lcm = (x * y) / gcd;

        System.out.println("GCD = " + gcd);
        System.out.println("LCM = " + lcm);
    }
}
