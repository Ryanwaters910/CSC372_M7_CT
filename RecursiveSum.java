// CSC372 - Module 5 Portfolio Milestone
// Ryan Waters - Recursive sum of five numbers using recursion
// Notes: validates numeric input; documents that sum() adds the first n elements;
// includes an iterative equivalent to discuss performance tradeoffs.

import java.util.Scanner;

public class RecursiveSum {

    /**
     * Recursively sums the FIRST n elements of the array (indices 0..n-1).
     * Base case: n == 0 returns 0.0
     * Recursive step: sum(n-1) + arr[n-1]
     */
    private static double sum(double[] arr, int n) {
        if (n == 0) return 0.0;               // base case
        return sum(arr, n - 1) + arr[n - 1];  // recursive case
    }

    /**
     * Iterative equivalent for discussion: sums the FIRST n elements.
     * (Generally more performant for simple reductions; included for comparison.)
     */
    private static double iterativeSum(double[] arr, int n) {
        double total = 0.0;
        for (int i = 0; i < n; i++) total += arr[i];
        return total;
    }

    // Read exactly count numbers from stdin with validation
    private static double[] readNumbers(Scanner sc, int count) {
        double[] values = new double[count];
        for (int i = 0; i < count; i++) {
            while (true) {
                System.out.print("Enter number " + (i + 1) + " of " + count + ": ");
                if (sc.hasNextDouble()) {
                    values[i] = sc.nextDouble();
                    break;
                } else {
                    String bad = sc.next();
                    System.out.println("'" + bad + "' isn't a valid number. Try again.");
                }
            }
        }
        return values;
    }

    public static void main(String[] args) {
        final int COUNT = 5;
        System.out.println("=== Module 5: Recursive Sum of " + COUNT + " Numbers ===");

        try (Scanner sc = new Scanner(System.in)) {
            double[] values = readNumbers(sc, COUNT);

            // Primary result (recursive) — satisfies assignment requirements
            double totalRecursive = sum(values, values.length);

            // Optional comparison (iterative) — shows tradeoff understanding
            double totalIterative = iterativeSum(values, values.length);

            // Optional partial-sum example (first 3 numbers) — shows “first n” capability
            int k = Math.min(3, values.length);
            double partial = sum(values, k);

            System.out.print("You entered: ");
            for (int i = 0; i < values.length; i++) {
                System.out.print(values[i]);
                if (i < values.length - 1) System.out.print(", ");
            }
            System.out.println();

            System.out.printf("Recursive Sum (all %d) = %.6f%n", values.length, totalRecursive);
            System.out.printf("Iterative Sum (all %d) = %.6f%n", values.length, totalIterative);
            System.out.printf("Recursive Partial Sum (first %d) = %.6f%n", k, partial);
        }
    }
}