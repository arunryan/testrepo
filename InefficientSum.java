/**
 * Inefficient Sum Calculator
 *
 * Calculates:
 *   S(n) = sum_{i=1..n} sum_{j=1..i} j
 *
 * This intentionally uses nested loops (O(n²)) to demonstrate an inefficient
 * approach. See {@link OptimizedSum} for faster alternatives.
 */
public class InefficientSum {

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 10000;
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }

        long startTime = System.nanoTime();
        long total = calculateInefficientSum(n);
        long elapsed = System.nanoTime() - startTime;

        System.out.println("Inefficient total sum: " + total);
        System.out.println("Time: " + elapsed + " ns");
    }

    /**
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     */
    public static long calculateInefficientSum(int n) {
        long total = 0L;
        for (int i = 1; i <= n; i++) {
            total += sumUpTo(i);
        }
        return total;
    }

    private static long sumUpTo(int num) {
        long sum = 0L;
        for (int j = 1; j <= num; j++) {
            sum += j;
        }
        return sum;
    }
}
