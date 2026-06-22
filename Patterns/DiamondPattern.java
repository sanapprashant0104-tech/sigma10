package Patterns;

public class DiamondPattern {
    public static void main(String[] args) {
        diamond1(5);

        System.out.println("\n");

        diamond2(5);
    }

    static void diamond1(int n) {
        System.out.println("Method 1");
        
        // first half - upper part
        for (int i = 1; i <= n ; i++) {      // i < n
            // spaces
            for (int j = 1; j <= (n-i) ; j++) {
                System.out.print(" ");
            }

            // stars
            for (int j = 1; j <= i ; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // second half - lower part
        for (int i = n; i >= 1 ; i--) {
            // spaces
            for (int j = 1; j <= (n-i) ; j++) {
                System.out.print(" ");
            }

            // stars
            for (int j = 1; j <= i ; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    static void diamond2(int n) {
        System.out.println("Method 2");

        // first half - upper part
        for (int i = 1; i < n ; i++) {      // i <= n
            // spaces
            for (int j = 1; j <= (n-i) ; j++) {
                System.out.print("  ");
            }

            // stars
            for (int j = 1; j <= (2 * i - 1) ; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // second half - lower part
        for (int i = n; i >= 1 ; i--) {
            // spaces
            for (int j = 1; j <= (n-i) ; j++) {
                System.out.print("  ");
            }

            // stars
            for (int j = 1; j <= (2 * i - 1) ; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
