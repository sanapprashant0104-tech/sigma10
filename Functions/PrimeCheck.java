package Functions;

public class PrimeCheck {
    public static void main(String[] args) {
        System.out.println(isPrime(7));
    }

    static  boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        for (int i = 2; i*i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
