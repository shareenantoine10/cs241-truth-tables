import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RecurrenceClosedForm {

    // Print required banner on line 1 using name, ID 24770719, keyword, and live clock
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

    // Print characteristic roots and constants p, q for initial inspection
    static void inspectRootsAndExact(int c1, int c2, long s1, long s2, int n) {
        BigInteger[] seq = exactSequence(c1, c2, s1, s2, n);
        double disc = (double) c1 * c1 + 4.0 * c2;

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
        System.out.println("Exact S(" + n + ") = " + seq[n]);
        System.out.println();
    }

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");
        inspectRootsAndExact(2, 3, 3, 1, 10);
    }
}