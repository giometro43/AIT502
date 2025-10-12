package m4b;
/**@author Giovanni Castillo AIT502-11
Module: Tracing
Assignment: M4B-21
Program: 456 Trace Greatest Common Divisor
*/
/** REQUIREMENTS:
 * Trace the recursive method to compute the GCD of two numbers.
 * Run the program for inputs: (3, 9), (75, 256), (48, 160).
 */
/*Test:
 * Run the program for the following inputs, 
 * and include a screenshot for each run, 
 * showing the console outputs:
 * 3, 9
 * 75, 256
 * 48, 160*/
public class P456TraceGreatestCommonDivisor {
    /**
     * Compute the GCD of two numbers recursively using Euclid's algorithm.
     * @param a - first positive integer
     * @param b - second positive integer
     * @return - the greatest common divisor
     */
    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    /**
     * Trace the recursive method to compute the GCD of two numbers.
     * @param space - indentation for tracing
     * @param a - first positive integer
     * @param b - second positive integer
     * @return - the greatest common divisor
     */
    public static int gcdTrace(String space, int a, int b) {
        System.out.printf("%sCompute gcd(%d, %d)\n", space, a, b);
        if (b == 0) {
            System.out.printf("%sreturn gcd(%d, 0) = %d\n", space, a, a);
            return a;
        }
        int g = gcdTrace(space + "| ", b, a % b);
        System.out.printf("%sreturn gcd(%d, %d) = gcd(%d, %d) = %d\n", space, a, b, b, a % b, g);
        return g;
    }

    public static void main(String[] args) {
        System.out.println("Trace GCD by Giovanni Castillo on 09/21/2025");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter two positive integers (a b) to trace gcd(a, b): ");
       
        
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
        System.out.printf("\nTracing gcd(%d, %d):\n", a, b);
        int result = gcdTrace("", a, b);
        System.out.printf("gcd(%d, %d) = %d\n", a, b, result);
        scanner.close();
    }
}
