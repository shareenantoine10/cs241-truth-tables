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

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");

        int[] sample = {8, 5, 6, 4, 7, 2, 3, 1};
        mergeComparisons = 0;
        int[] sorted = mergeSort(sample);

        System.out.println("Input list       : " + Arrays.toString(sample));
        System.out.println("Sorted list      : " + Arrays.toString(sorted));
        System.out.println("Merge comparisons: " + mergeComparisons);
        System.out.println("Worst-case bound : " + worstCaseComparisons(sample.length));
    }
}