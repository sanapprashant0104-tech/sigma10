package Patterns;

public class ButterflyPattern {
    public static void main(String[] args) {
        ButterflyPattern BP = new ButterflyPattern();
        BP.butterfly(6);
    }

    void butterfly(int n) {

        // 1st half - upper part
        for (int i = 1; i <= n; i++) {   // i < n

            // stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // space
            for (int j = 1; j <= 2*(n-i); j++) {
                System.out.print("  ");
            }

            // stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 2nd half - lower part
        for (int i = n; i >= 1; i--) {

            // stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // space
            for (int j = 1; j <= 2*(n-i); j++) {
                System.out.print("  ");
            }

            // stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
