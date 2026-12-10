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

    // Method (a): count integers k in 1..n where gcd(k, n) == 1
    static int phiByCounting(int n) {
        int count = 0;
        for (int k = 1; k <= n; k++) {
            if (gcd(k, n) == 1) {
                count++;
            }
        }
        return count;
    }

    // Method (b): integer-only formula using distinct prime factors p of n
    static int phiByFormula(int n, List<int[]> factors) {
        int result = n;
        for (int i = 0; i < factors.size(); i++) {
            int p = factors.get(i)[0];
            result = (result / p) * (p - 1);
        }
        return result;
    }

    // Format prime factors cleanly; n = 1 has no prime factors
    static String formatFactors(List<int[]> factors) {
        if (factors.isEmpty()) {
            return "none (1 has no prime factors)";
        }
        String text = "";
        for (int i = 0; i < factors.size(); i++) {
            if (i > 0) {
                text += " * ";
            }
            text += factors.get(i)[0] + "^" + factors.get(i)[1];
        }
        return text;
    }

    // Print factorization and both phi(n) values for one positive integer n
    static void inspectNumber(String label, int n) {
        List<int[]> factors = primeFactorization(n);
        int counted = phiByCounting(n);
        int formula = phiByFormula(n, factors);

        System.out.println("=== " + label + ": n = " + n + " ===");
        System.out.println("Prime factorization : " + formatFactors(factors));
        System.out.println("phi(n) by counting  : " + counted);
        System.out.println("phi(n) by formula   : " + formula);
        System.out.println("Methods match       : " + (counted == formula));
        System.out.println();
    }

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");

        inspectNumber("Edge Case", 1);
        inspectNumber("Sample", 12);
        inspectNumber("Divisor Sum Target", 360);

        int d = 719;
        int personalN = 1000 + d;
        inspectNumber("Personal Test (ID 24770719)", personalN);
    }
}