/**
 * Optimized Sum Calculator
 * 
 * This class demonstrates efficient ways to calculate sums of natural numbers.
 * It includes multiple optimization techniques and performance benchmarking.
 * 
 * @author Optimized Version
 * @version 2.0
 */
public class OptimizedSum {

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 10_000;
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        
        // Benchmark different approaches
        System.out.println("=== Sum Calculation Performance Comparison ===\n");
        
        // Method 1: Original inefficient approach (for comparison)
        long startTime = System.nanoTime();
        long inefficientResult = calculateInefficientSum(n);
        long inefficientTime = System.nanoTime() - startTime;
        
        // Method 2: Optimized using mathematical formula
        startTime = System.nanoTime();
        long optimizedResult = calculateOptimizedSum(n);
        long optimizedTime = System.nanoTime() - startTime;
        
        // Method 3: Using arithmetic progression formula
        startTime = System.nanoTime();
        long arithmeticResult = calculateArithmeticSum(n);
        long arithmeticTime = System.nanoTime() - startTime;
        
        // Method 4: Using stream API (modern Java approach)
        startTime = System.nanoTime();
        long streamResult = calculateStreamSum(n);
        long streamTime = System.nanoTime() - startTime;
        
        // Display results
        System.out.println("Results:");
        System.out.println("Inefficient Method: " + inefficientResult + " (Time: " + inefficientTime + " ns)");
        System.out.println("Optimized Method:  " + optimizedResult + " (Time: " + optimizedTime + " ns)");
        System.out.println("Arithmetic Method: " + arithmeticResult + " (Time: " + arithmeticTime + " ns)");
        System.out.println("Stream Method:     " + streamResult + " (Time: " + streamTime + " ns)");
        
        // Performance improvement calculation
        if (inefficientTime > 0 && arithmeticTime > 0) {
            double improvement = (double) inefficientTime / arithmeticTime;
            System.out.println("\nPerformance Improvement: " + String.format("%.2f", improvement) + "x faster");
        }
        
        // Verify all methods give same result
        if (inefficientResult == optimizedResult && 
            optimizedResult == arithmeticResult && 
            arithmeticResult == streamResult) {
            System.out.println("✅ All methods produce identical results");
        } else {
            System.out.println("❌ Results don't match - check implementation");
        }
    }
    
    /**
     * Original inefficient method for comparison
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     */
    public static long calculateInefficientSum(int n) {
        long total = 0;
        for (int i = 1; i <= n; i++) {
            total += sumUpTo(i);
        }
        return total;
    }
    
    /**
     * Optimized method using mathematical formula
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static long calculateOptimizedSum(int n) {
        long total = 0;
        for (int i = 1; i <= n; i++) {
            // Use formula: sum(1 to i) = i(i+1)/2
            total += ((long) i * (i + 1)) / 2;
        }
        return total;
    }
    
    /**
     * Using arithmetic progression formula
     * Time Complexity: O(1)
     * Space Complexity: O(1)
     */
    public static long calculateArithmeticSum(int n) {
        // Formula: sum of sum(1 to i) for i=1 to n = n(n+1)(n+2)/6
        //
        // Do it safely in long without intermediate overflow:
        // reduce by 2 and 3 before multiplying.
        long a = n;
        long b = (long) n + 1;
        long c = (long) n + 2;

        // divide by 2
        if ((a & 1L) == 0) a /= 2;
        else if ((b & 1L) == 0) b /= 2;
        else c /= 2;

        // divide by 3
        if (a % 3 == 0) a /= 3;
        else if (b % 3 == 0) b /= 3;
        else c /= 3;

        // multiplyExact gives a clear failure if still overflowing long
        return Math.multiplyExact(Math.multiplyExact(a, b), c);
    }
    
    /**
     * Modern Java approach using streams
     * Time Complexity: O(n)
     * Space Complexity: O(n) for stream creation
     */
    public static long calculateStreamSum(int n) {
        return java.util.stream.IntStream.rangeClosed(1, n)
                .mapToLong(i -> ((long) i * (i + 1)) / 2)
                .sum();
    }
    
    /**
     * Original inefficient helper method
     */
    private static long sumUpTo(int num) {
        long sum = 0;
        for (int j = 1; j <= num; j++) {
            sum += j;
        }
        return sum;
    }
} 