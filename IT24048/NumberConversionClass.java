package it.24048.ClassNames;

public class NumberConversionClass {

    public static NumberConversionClass obj = new NumberConversionClass();

    public void convert(int number) {
        System.out.println("Decimal: " + number);
        System.out.println("Binary: " + Integer.toBinaryString(number));
        System.out.println("Octal: " + Integer.toOctalString(number));
        System.out.println("Hexa: " + Integer.toHexString(number));
    }
}
