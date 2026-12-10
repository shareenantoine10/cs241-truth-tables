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

    // Print initial gcd results for a single pair (a, b) with a > b
    static void checkPair(String label, int a, int b) {
        int[] iterRes = gcdIterative(a, b);
        int gRec = gcdRecursive(a, b);

        System.out.println("=== " + label + ": a = " + a + ", b = " + b + " ===");
        System.out.println("Iterative gcd : " + iterRes[0] + " (divisions: " + iterRes[1] + ")");
        System.out.println("Recursive gcd : " + gRec);
        System.out.println();
    }

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");
        checkPair("Initial Table Pair", 1071, 462);
    }
}