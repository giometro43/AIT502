package m4b;
/**@author Giovanni Castillo AIT502-11
Module: Tracing
Assignment: M4B-21
Program: 455 Trace Harmonic Number
*/
/** REQUIREMENTS:
 * Trace the recursive method to compute the harmonic number. 
 * Hn = 1 + 1/2 + 1/3 + ... + 1/n
 * Run the program for inputs: 1, 4, 10.
 */
/*Test:
 * Run the program for the following inputs, 
 * and include a screenshot for each run, 
 * showing the console output:
 * 1
 * 4
 * 10*/
public class P455TraceHarmonicNumber {
    /**
     * Compute the nth harmonic number recursively.
     * @param n - the number for which we compute the harmonic number (positive integer)
     * @return - a double with the computed result
     */
    public static double harmonic(int n) {
        if (n == 1) return 1.0;
        return 1.0 / n + harmonic(n - 1);
    }

    /**
     * Trace the recursive method to compute the harmonic number.
     * @param space - indentation for tracing
     * @param n - the number for which we compute the harmonic number (positive integer)
     * @return - a double with the computed result
     */
    public static double harmonicTrace(String space, int n) {
        System.out.printf("%sCompute harmonic(%d)\n", space, n);
        if (n == 1) {
            System.out.printf("%sreturn harmonic(1) = 1.0\n", space);
            return 1.0;
        }
        double h = harmonicTrace(space + "| ", n - 1);
        double result = h + 1.0 / n;
        System.out.printf("%sreturn harmonic(%d) = harmonic(%d) + 1/%d = %.8f + %.8f = %.8f\n", space, n, n - 1, n, h, 1.0 / n, result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Trace Harmonic Number by Giovanni Castillo on 09/21/2025");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter a positive integer n to trace harmonic(n): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a positive integer.");
            scanner.close();
            return;
        }
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
            scanner.close();
            return;
        }
        System.out.printf("\nTracing harmonic(%d):\n", n);
        double result = harmonicTrace("", n);
        System.out.printf("harmonic(%d) = %.8f\n", n, result);
        scanner.close();
    }
}

