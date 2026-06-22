package Patterns;

public class SolidRhombus {
    public static void main(String[] args) {
        rhomnus1(5);

        System.out.println("\n");

        rhomnus2(5);  // more readable
    }

    static  void rhomnus1(int n) {
        System.out.println("Method 1");
        for (int i = n; i >= 1; i--) {

            // space
            for (int j = 1; j < i; j++) {
                System.out.print("  ");
            }

            //stars
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    static  void rhomnus2(int n) {
        System.out.println("Method 2");
        for (int i = 1; i <= n; i++) {

            // space
            for (int j = 1; j <= n-i; j++) {
                System.out.print("  ");
            }

            //stars
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
