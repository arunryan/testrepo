/**
 * Inefficient sum calculator (baseline).
 *
 * Computes:
 *   \u2211_{i=1..n} \u2211_{j=1..i} j
 *
 * This is intentionally inefficient (O(n^2)) to serve as a baseline for
 * comparisons against optimized implementations in {@code OptimizedSum}.
 */
public class InefficientSum {

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 10_000;
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }

        long total = 0;

        // Inefficient method: for each i from 1..n, sum 1..i again and again.
        for (int i = 1; i <= n; i++) {
            total += sumUpTo(i);
        }

        System.out.println("Inefficient total sum: " + total);
    }

    // This function calculates the sum from 1 to num using a loop (O(num)).
    private static long sumUpTo(int num) {
        long sum = 0;
        for (int j = 1; j <= num; j++) {
            sum += j;
        }
        return sum;
    }
}
