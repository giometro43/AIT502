package m4b;

import java.util.Scanner;

/**@author Giovanni Castillo AIT502-11
Module: Tracing
Assignment: M4B-21
Program: 453 Compare Greatest Common Divisor
*/
/** REQUIREMENTS:
 * Compute the greatest common divisor using both a recursive 
 * and an iterative method and compare the results.
 * Run the program for inputs: (3, 9), (75, 256), (48, 160).
 */
/* Test:
 * Run the program for the following inputs, 
 * and include a screenshot for each run, 
 * showing the console outputs:
 * 3, 9
 * 75, 256
 * 48, 160*/
public class P453CompareGreatestCommonDivisor {
    /**
     * Computes the GCD of two numbers recursively using Euclid's algorithm.
     */
    public static int gcdRecursive(int a, int b) {
        if (b == 0) return a;
        return gcdRecursive(b, a % b);
    }

    /**
     * Computes the GCD of two numbers iteratively using Euclid's algorithm.
     */
    public static int gcdIterative(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println("Compare GCD by Giovanni Castillo on 09/21/2025");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter two positive integers (a b) to compute GCD: ");
        
        
        int a = scanner.nextInt();
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter two positive integers.");
            scanner.close();
            return;
        }
        int b = scanner.nextInt();
        if (a <= 0 || b <= 0) {
            System.out.println("Please enter two positive integers.");
            scanner.close();
            return;
        }
        int rec = gcdRecursive(a, b);
        int iter = gcdIterative(a, b);
        System.out.printf("a = %d, b = %d: Recursive GCD = %d, Iterative GCD = %d\n", a, b, rec, iter);
        scanner.close();
    }
}
// gcastil9@gmu.edu
