import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class MergeSortAnalysis {

    static long mergeComparisons = 0;

    // Print required banner on line 1 using name, ID 24770719, keyword, and live clock
    static void printBanner(String keyword) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("CS241 | Shareen Antoine | 24770719 | " + keyword + " | " + now);
    }

    // Worst-case merge comparison formula for power-of-2 size n: n * log2(n) - n + 1
    static int worstCaseComparisons(int n) {
        int log2n = 31 - Integer.numberOfLeadingZeros(n);
        return n * log2n - n + 1;
    }

    // Split array in half, sort each side recursively, and merge with comparison counting
    static int[] mergeSort(int[] arr) {
        if (arr.length <= 1) {
            return Arrays.copyOf(arr, arr.length);
        }
        int mid = arr.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));
        return merge(left, right);
    }

    // Merge two sorted arrays and count only comparisons between L[i] and R[j]
    static int[] merge(int[] left, int[] right) {
        int[] merged = new int[left.length + right.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {
            mergeComparisons++;
            if (left[i] <= right[j]) {
                merged[k++] = left[i++];
            } else {
                merged[k++] = right[j++];
            }
        }

        while (i < left.length) {
            merged[k++] = left[i++];
        }
        while (j < right.length) {
            merged[k++] = right[j++];
        }
        return merged;
    }

    // Advance permutation to next lexicographical ordering; false when at last ordering
    static boolean nextPermutation(int[] perm) {
        int i = perm.length - 2;
        while (i >= 0 && perm[i] >= perm[i + 1]) {
            i--;
        }
        if (i < 0) {
            return false;
        }
        int j = perm.length - 1;
        while (perm[j] <= perm[i]) {
            j--;
        }
        int temp = perm[i];
        perm[i] = perm[j];
        perm[j] = temp;

        int left = i + 1;
        int right = perm.length - 1;
        while (left < right) {
            int swapTemp = perm[left];
            perm[left] = perm[right];
            perm[right] = swapTemp;
            left++;
            right--;
        }
        return true;
    }

    // Scan all 8! = 40,320 permutations of 1..8 and track maximum merge comparisons
    static void checkAllEightPermutations() {
        int[] perm = {1, 2, 3, 4, 5, 6, 7, 8};
        long totalPerms = 0;
        long maxComps = -1;
        int[] bestWitness = null;

        do {
            totalPerms++;
            mergeComparisons = 0;
            mergeSort(perm);
            if (mergeComparisons > maxComps) {
                maxComps = mergeComparisons;
                bestWitness = Arrays.copyOf(perm, perm.length);
            }
        } while (nextPermutation(perm));

        System.out.println("Permutations checked : " + totalPerms);
        System.out.println("Max merge comparisons: " + maxComps + " (worst-case formula: " + worstCaseComparisons(8) + ")");
        System.out.println("Example max list     : " + Arrays.toString(bestWitness));
        System.out.println();
    }

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");
        checkAllEightPermutations();
    }
}