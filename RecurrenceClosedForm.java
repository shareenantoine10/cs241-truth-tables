import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RecurrenceClosedForm {

    // Print required banner on line 1 using name, student ID 24770719, keyword, and live clock
    static void printBanner(String keyword) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("CS241 | Shareen Antoine | 24770719 | " + keyword + " | " + now);
    }

    // Compute S(1)..S(n) iteratively with exact integer arithmetic
    static BigInteger[] exactSequence(int c1, int c2, long s1, long s2, int n) {
        BigInteger[] seq = new BigInteger[Math.max(n, 2) + 1];
        seq[1] = BigInteger.valueOf(s1);
        if (n >= 2) {
            seq[2] = BigInteger.valueOf(s2);
        }
        BigInteger b1 = BigInteger.valueOf(c1);
        BigInteger b2 = BigInteger.valueOf(c2);
        for (int k = 3; k <= n; k++) {
            seq[k] = b1.multiply(seq[k - 1]).add(b2.multiply(seq[k - 2]));
        }
        return seq;
    }

    // Intentional bug: uses exponent k instead of k - 1 on root powers
    static double closedFormDouble(int c1, int c2, long s1, long s2, int k) {
        double disc = (double) c1 * c1 + 4.0 * c2;
        if (Math.abs(disc) == 0.0) {
            double r = c1 / 2.0;
            double p = (double) s1;
            double q = (r == 0.0) ? 0.0 : ((double) s2 - p * r) / r;
            return p * Math.pow(r, k) + q * (k - 1) * Math.pow(r, k);
        }
        double sqrtDisc = Math.sqrt(disc);
        double r1 = (c1 + sqrtDisc) / 2.0;
        double r2 = (c1 - sqrtDisc) / 2.0;
        double q = ((double) s2 - (double) s1 * r1) / (r2 - r1);
        double p = (double) s1 - q;
        return p * Math.pow(r1, k) + q * Math.pow(r2, k);
    }

    static void inspectCase(String label, int c1, int c2, long s1, long s2, int n) {
        BigInteger[] seq = exactSequence(c1, c2, s1, s2, n);
        System.out.println("=== " + label + " ===");
        System.out.println("Exact S(" + n + ")      : " + seq[n]);
        System.out.println("Closed-form S(" + n + "): " + closedFormDouble(c1, c2, s1, s2, n));
        System.out.println();
    }

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");
        inspectCase("Test 1", 2, 3, 3, 1, 10);

        int d1 = 0;
        int d2 = 7;
        int d3 = 1;
        int d4 = 9;
        inspectCase("Personal Test (ID 24770719)", 1 + (d1 % 4), 1 + (d2 % 3), d3 + 1, d4 + 2, 40);
    }
}