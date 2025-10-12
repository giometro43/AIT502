package m4b;

import java.util.Scanner;
/**@author Giovanni Castillo AIT502-11
Module: Tracing
Assignment: M4B-21
Program: 451 Compare Factorial
*/
/** REQUIREMENTS:
 * Computes the factorial of a number using both a recursive method 
 * and an iterative method and discusses the differences.
 * Run the program for inputs: 1, 4, 10.
 */
/* Test:
 * Run the program for the following inputs,
 * and include a screenshot for each run, 
 * showing the console output:
 * 1
 * 4
 * 10*/
public class P451CompareFactorial {
	
	/**
	 * Compute the factorial of a number n, using a recursive implementation
	 * @param n - the number for which we compute the factorial (positive integer)
	 * @return - a long with the computed result if possible
	 */
	public static long factorialRecursive(int n) {
		if (n==1) return 1;
		return factorialRecursive(n-1)*n;
	}
	/**
	 * Compute the factorial of a number n, using a iterative implementation
	 * @param n - the number for which we compute the factorial (positive integer)
	 * @return - a long with the computed result if possible
	 */
	public static long factorialIterative(int n) {
		long result = 1;
		for (int i=2; i<=n; i++) {
			result *= i;
		}
		return result;
	}
    public static void main(String[] args) {
        System.out.println("Compare Factorial by Giovanni Castillo on 09/21/2025");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a positive integer to compute factorial: ");
            int n = scanner.nextInt();
            if (n == 0) break;
            if (n < 0) {
                System.out.println("Please enter a positive integer.");
                continue;
            }
            long rec = factorialRecursive(n);
            long iter = factorialIterative(n);
            System.out.printf("n = %d: Recursive = %d, Iterative = %d\n", n, rec, iter);
        }
        scanner.close();
    }
}