package m4b;
/**@author Giovanni Castillo AIT502-11
Module: Tracing
Assignment: M4B-21
Program: 454 Trace Factorial
*/
/** REQUIREMENTS:
 * Trace the recursive method to compute the factorial of a number n.
 * n! = 1 x 2 x 3 x ... x n
 * Run the program for inputs: 1, 4, 10.
 */
/*Test:
 * Run the program for the following inputs, 
 * and include a screenshot for each run, 
 * showing the console output:
 * 1
 * 4
 * 10*/
public class P454TraceFactorial {
	/**
	 * Compute the factorial of a number n, using a recursive implementation
	 * @param n - the number for which we compute the factorial (positive integer)
	 * @return - a long with the computed result if possible
	 */
	
	public static long factorial(int n) {
		if (n==1) return 1;
		return factorial(n-1)*n;
	}
	
	/**
	 * Trace the recursive method to compute the factorial of a number n, using a recursive implementation
	 * @param n - the number for which we compute the factorial (positive integer)
	 * @return - a long with the computed result if possible
	 */
	public static long factorialTrace(String space,int n) {
		System.out.printf("%sCompute factorial(%d)\n", space, n);
		if (n==1) {
			System.out.printf("%sreturn factorial(1) =1\n", space);
			return 1;
		}
		long f = factorialTrace(space + "| ", n-1);
		System.out.printf("%s return factorial(%d)=%d*%d=%d\n",space ,n,f,n,f*n);
		return f*n;
	}
	
	
	
    public static void main(String[] args) {
        System.out.println("Trace Factorial by Giovanni Castillo on 09/21/2025");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter a positive integer n to trace factorial(n): ");
       
        
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
            scanner.close();
            return;
        }
        System.out.printf("\nTracing factorial(%d):\n", n);
        long result = factorialTrace("", n);
        System.out.printf("factorial(%d) = %d\n", n, result);
        scanner.close();
    }
}



