package m4b;

import java.util.Scanner;
/**@author Giovanni Castillo AIT502-11
Module: Tracing
Assignment: M4B-21
Program: 452 Compare Harmonic Number
*/
/** REQUIREMENTS:
 * Compute the harmonic number using both a recursive and 
 * an iterative method and compare the results. 
 * Hn = 1 + 1/2 + 1/3 + ... + 1/n.
 * Run the program for inputs: 1, 4, 10.
 */
/* Test:
 * Run the program for the following inputs, 
 * and include a screenshot for each run, 
 * showing the console output:
 * 1
 * 4
 * 10 */
public class P452CompareHarmonicNumber {
    /**
     * Computes the nth harmonic number recursively.
     */
    public static double harmonicRecursive(int n) {
        if (n == 1) return 1.0;
        return 1.0 / n + harmonicRecursive(n - 1);
    }

    /**
     * Computes the nth harmonic number iteratively.
     */
    public static double harmonicIterative(int n) {
        double sum = 0.0;
        for (int i = 1; i <= n; i++) {
            sum += 1.0 / i;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Compare Harmonic Number by Giovanni Castillo on 09/21/2025");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a positive integer n to compute Hn (or 0 to exit): ");
            int n = scanner.nextInt();
            if (n == 0) break;
            if (n < 0) {
                System.out.println("Please enter a positive integer.");
                continue;
            }
            double rec = harmonicRecursive(n);
            double iter = harmonicIterative(n);
            System.out.printf("n = %d: Recursive = %.8f, Iterative = %.8f\n", n, rec, iter);
        }
        scanner.close();
    }
}
// gcastil9@gmu.edu