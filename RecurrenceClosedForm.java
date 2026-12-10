import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RecurrenceClosedForm {

    static long callCounter = 0;

    // Print required banner on line 1 using name, student ID 24770719, keyword, and live clock
    static void printBanner(String keyword) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("CS241 | Shareen Antoine | 24770719 | " + keyword + " | " + now);
    }

    // 1. Exact iterative sequence S(1)..S(n) using BigInteger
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

    // 2. Floating-point closed form for S(k) handling distinct real roots and repeated root
    static double closedFormDouble(int c1, int c2, long s1, long s2, int k) {
        double disc = (double) c1 * c1 + 4.0 * c2;
        if (Math.abs(disc) == 0.0) {
            double r = c1 / 2.0;
            double p = (double) s1;
            double q = (r == 0.0) ? 0.0 : ((double) s2 - p * r) / r;
            return p * Math.pow(r, k - 1) + q * (k - 1) * Math.pow(r, k - 1);
        }
        double sqrtDisc = Math.sqrt(disc);
        double r1 = (c1 + sqrtDisc) / 2.0;
        double r2 = (c1 - sqrtDisc) / 2.0;
        double q = ((double) s2 - (double) s1 * r1) / (r2 - r1);
        double p = (double) s1 - q;
        return p * Math.pow(r1, k - 1) + q * Math.pow(r2, k - 1);
    }

    // 3. First k >= 1 where rounded closed form differs from exact S(k)
    static int firstMismatch(int c1, int c2, long s1, long s2, int maxK) {
        BigInteger[] exact = exactSequence(c1, c2, s1, s2, maxK);
        for (int k = 1; k <= maxK; k++) {
            double approx = closedFormDouble(c1, c2, s1, s2, k);
            BigInteger rounded = new BigDecimal(Double.toString(approx))
                    .setScale(0, RoundingMode.HALF_UP)
                    .toBigInteger();
            if (!rounded.equals(exact[k])) {
                return k;
            }
        }
        return -1;
    }

    // 4. Naive recursion (no stored values) with call counter
    static BigInteger naiveRecursive(int c1, int c2, long s1, long s2, int k) {
        callCounter++;
        if (k == 1) {
            return BigInteger.valueOf(s1);
        }
        if (k == 2) {
            return BigInteger.valueOf(s2);
        }
        BigInteger b1 = BigInteger.valueOf(c1);
        BigInteger b2 = BigInteger.valueOf(c2);
        return b1.multiply(naiveRecursive(c1, c2, s1, s2, k - 1))
                 .add(b2.multiply(naiveRecursive(c1, c2, s1, s2, k - 2)));
    }

    static void analyzeCase(String label, int c1, int c2, long s1, long s2, int n, int mismatchLimit) {
        BigInteger[] seq = exactSequence(c1, c2, s1, s2, n);
        double disc = (double) c1 * c1 + 4.0 * c2;

        System.out.println("=== " + label + " ===");
        System.out.println("c1=" + c1 + ", c2=" + c2 + ", S(1)=" + s1 + ", S(2)=" + s2 + ", n=" + n);

        if (Math.abs(disc) == 0.0) {
            double r = c1 / 2.0;
            double p = (double) s1;
            double q = (r == 0.0) ? 0.0 : ((double) s2 - p * r) / r;
            System.out.println("Repeated root r = " + r + " | p = " + p + ", q = " + q);
        } else {
            double sqrtDisc = Math.sqrt(disc);
            double r1 = (c1 + sqrtDisc) / 2.0;
            double r2 = (c1 - sqrtDisc) / 2.0;
            double q = ((double) s2 - (double) s1 * r1) / (r2 - r1);
            double p = (double) s1 - q;
            System.out.println("Roots r1 = " + r1 + ", r2 = " + r2 + " | p = " + p + ", q = " + q);
        }

        System.out.println("Exact S(" + n + ")      : " + seq[n]);
        System.out.println("Closed-form S(" + n + "): " + closedFormDouble(c1, c2, s1, s2, n));

        int mismatch = firstMismatch(c1, c2, s1, s2, mismatchLimit);
        System.out.println("First mismatch (up to k=" + mismatchLimit + "): "
                + (mismatch == -1 ? "none" : "k = " + mismatch));

        int[] naiveNs = {10, 20, 25};
        for (int idx = 0; idx < naiveNs.length; idx++) {
            int nk = naiveNs[idx];
            callCounter = 0;
            BigInteger val = naiveRecursive(c1, c2, s1, s2, nk);
            System.out.println("Naive n=" + nk + " -> S(" + nk + ")=" + val + ", calls=" + callCounter);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");

        analyzeCase("Test 1", 2, 3, 3, 1, 10, 80);
        analyzeCase("Test 2 (Repeated Root)", 8, -16, 1, 12, 10, 80);
        analyzeCase("Test 3", 6, -5, 5, 13, 10, 80);
        analyzeCase("Test 4 (Fibonacci)", 1, 1, 1, 1, 100, 100);

        int d1 = 0;
        int d2 = 7;
        int d3 = 1;
        int d4 = 9;
        analyzeCase("Personal Test (ID 24770719)", 1 + (d1 % 4), 1 + (d2 % 3), d3 + 1, d4 + 2, 40, 100);
    }
}
