import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EuclideanThreeWays {

    // Print required banner on line 1 with name, student ID 24770719, keyword, and system clock
    static void printBanner(String keyword) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("CS241 | Shareen Antoine | 24770719 | " + keyword + " | " + now);
    }

    // Iterative Euclidean algorithm returning {gcd, divisionCount}
    static int[] gcdIterative(int a, int b) {
        int curA = a;
        int curB = b;
        int divisions = 0;
        while (curB != 0) {
            int rem = curA % curB;
            curA = curB;
            curB = rem;
            divisions++;
        }
        return new int[] {curA, divisions};
    }

    // Recursive Euclidean algorithm returning gcd(a, b)
    static int gcdRecursive(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcdRecursive(b, a % b);
    }

    // Recursive extended Euclidean algorithm returning {g, x, y} with a*x + b*y = g
    static long[] extendedGcd(long a, long b) {
        if (b == 0) {
            return new long[] {a, 1L, 0L};
        }
        long[] sub = extendedGcd(b, a % b);
        long g = sub[0];
        long x1 = sub[1];
        long y1 = sub[2];
        long q = a / b;
        long x = y1;
        long y = x1 - q * y1;
        return new long[] {g, x, y};
    }

    // Count decimal digits of a positive integer using repeated division by 10
    static int countDigits(int n) {
        int digits = 0;
        int val = n;
        while (val > 0) {
            val = val / 10;
            digits++;
        }
        return digits;
    }

    // Compute textbook upper bound log_{1.5}(a) - 1 using natural logarithms
    static double log15MinusOne(int a) {
        return (Math.log(a) / Math.log(1.5)) - 1.0;
    }

    // Evaluate and print all required metrics for a single pair (a, b) with a > b
    static void analyzePair(String label, int a, int b) {
        int[] iterRes = gcdIterative(a, b);
        int gRec = gcdRecursive(a, b);
        long[] extRes = extendedGcd(a, b);
        long checkVal = (long) a * extRes[1] + (long) b * extRes[2];
        int lameBound = 5 * countDigits(b);
        double textBound = log15MinusOne(a);

        System.out.println("=== " + label + ": a = " + a + ", b = " + b + " ===");
        System.out.println("Iterative gcd : " + iterRes[0] + " (divisions: " + iterRes[1] + ")");
        System.out.println("Recursive gcd : " + gRec);
        System.out.printf("Extended Euclid: g = %d, x = %d, y = %d%n", extRes[0], extRes[1], extRes[2]);
        System.out.println("Check a*x + b*y : " + a + "*(" + extRes[1] + ") + " + b + "*(" + extRes[2] + ") = " + checkVal);
        System.out.printf("Bounds        : Lame = %d, log_1.5(a) - 1 = %.2f%n%n", lameBound, textBound);
    }

    // Search all pairs 1 <= b < a <= 1000 for maximum divisions (expects a = 987, b = 610, 14 divisions)
    static void findWorstPairUpTo1000() {
        int bestA = 1;
        int bestB = 1;
        int maxDivs = -1;

        for (int a = 2; a <= 1000; a++) {
            for (int b = 1; b < a; b++) {
                int[] res = gcdIterative(a, b);
                if (res[1] > maxDivs) {
                    maxDivs = res[1];
                    bestA = a;
                    bestB = b;
                }
            }
        }
        System.out.println("=== Worst Pair Search (1 <= b < a <= 1000) ===");
        System.out.println("Worst pair: a = " + bestA + ", b = " + bestB + " with " + maxDivs + " divisions");
        System.out.println();
    }

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");

        int[][] tablePairs = {
            {1071, 462},
            {89, 55},
            {252, 198},
            {1000, 999}
        };

        for (int i = 0; i < tablePairs.length; i++) {
            analyzePair("Table Case " + (i + 1), tablePairs[i][0], tablePairs[i][1]);
        }

        findWorstPairUpTo1000();

        int d = 719;
        int personalA = 1000 + d;
        int personalB = 100 + (d % 900);
        analyzePair("Personal Test (ID 24770719)", personalA, personalB);
    }
}