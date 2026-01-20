package it.24048.ClassNames;

public class SumClass {

    public static SumClass obj = new SumClass();

    public void calculateSum() {
        double sum = 0.0;

        for (double i = 1.0; i >= 0.1; i -= 0.1) {
            sum += i;
        }

        System.out.println("Sum = " + sum);
    }
}
