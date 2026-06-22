package Functions;

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary number to convert in decimal: ");
        int n = sc.nextInt();
        binToDec(n);
    }

    static void binToDec(int binNum) {
        int pow = 0;
        int dec = 0;

        while (binNum > 0) {
            int lastDigit = binNum % 10;
            dec = dec + (lastDigit * power(2, pow));  // Math.pow(base, exp) - built-in method for power
            pow++;
            binNum /= 10;
        }
        System.out.println(dec);
    }

    static int power(int base, int exp) {
        int result = 1;
        for (int i = 1; i <= exp; i++) {
            result *= base;
        }
        return result;
    }
}
