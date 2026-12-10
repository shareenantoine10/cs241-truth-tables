import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class EulerPhi {

    // Print required banner on line 1 using name, ID 24770719, keyword, and system clock
    static void printBanner(String keyword) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("CS241 | Shareen Antoine | 24770719 | " + keyword + " | " + now);
    }

    // Compute greatest common divisor using Euclid's algorithm
    static int gcd(int a, int b) {
        int x = a;
        int y = b;
        while (y != 0) {
            int rem = x % y;
            x = y;
            y = rem;
        }
        return x;
    }

    // Factor n into {prime, exponent} pairs using trial division up to sqrt(n)
    static List<int[]> primeFactorization(int n) {
        List<int[]> factors = new ArrayList<int[]>();
        int remaining = n;
        int p = 2;

        while ((long) p * p <= remaining) {
            int exp = 0;
            while (remaining % p == 0) {
                remaining = remaining / p;
                exp++;
            }
            if (exp > 0) {
                factors.add(new int[] {p, exp});
            }
            p++;
        }

        if (remaining > 1) {
            factors.add(new int[] {remaining, 1});
        }
        return factors;
    }

    // Count integers k in 1..n where gcd(k, n) == 1
    static int phiByCounting(int n) {
        int count = 0;
        for (int k = 1; k <= n; k++) {
            if (gcd(k, n) == 1) {
                count++;
            }
        }
        return count;
    }

    // Print prime factors and counting phi(n) for a sample value
    static void printSample(int n) {
        List<int[]> factors = primeFactorization(n);
        System.out.println("n = " + n + " | phi(n) by counting = " + phiByCounting(n));
        System.out.print("Prime factors: ");
        if (factors.isEmpty()) {
            System.out.println("none");
        } else {
            for (int i = 0; i < factors.size(); i++) {
                if (i > 0) {
                    System.out.print(" * ");
                }
                System.out.print(factors.get(i)[0] + "^" + factors.get(i)[1]);
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");
        printSample(1);
        printSample(12);
    }
}