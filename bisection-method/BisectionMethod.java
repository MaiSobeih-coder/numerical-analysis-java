import java.util.Scanner;

/**
 * Numerical Analysis: Bisection Method
 * Finds an approximate root of a continuous function f(x) on an interval [a, b]
 * where f(a) and f(b) have opposite signs.
 */
public class BisectionMethod {

    // Target function: f(x) = x^3 - x - 2
    public static double f(double x) {
        return Math.pow(x, 3) - x - 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input parameters
        System.out.print("Enter lower bound (a): ");
        double a = input.nextDouble();

        System.out.print("Enter upper bound (b): ");
        double b = input.nextDouble();

        System.out.print("Enter tolerance (TOL): ");
        double tol = input.nextDouble();

        System.out.print("Enter maximum iterations (N0): ");
        int maxIterations = input.nextInt();

        // Validate basic input constraints
        if (a >= b || tol <= 0 || maxIterations <= 0) {
            System.out.println("Error: Invalid input values. Ensure a < b, TOL > 0, and N0 > 0.");
            input.close();
            return;
        }

        // Step 1: Initialization
        int iteration = 1;
        double fa = f(a);
        double fb = f(b);

        // Ensure f(a) and f(b) have opposite signs (Intermediate Value Theorem)
        if (fa * fb >= 0) {
            System.out.println("Error: Invalid interval. f(a) and f(b) must have opposite signs.");
            input.close();
            return;
        }

        // Step 2: Iterative bisection loop
        while (iteration <= maxIterations) {
            // Step 3: Compute midpoint and evaluate function
            double p = a + (b - a) / 2.0;
            double fp = f(p);

            // Step 4: Check stopping condition
            if (fp == 0.0 || (b - a) / 2.0 < tol) {
                System.out.println("\n--- Solution Found ---");
                System.out.printf("Approximate root (p) : %.8f%n", p);
                System.out.printf("Function value f(p)  : %.8e%n", fp);
                System.out.println("Iterations used      : " + iteration);
                input.close();
                return;
            }

            // Step 5: Increment iteration counter
            iteration++;

            // Step 6: Update interval endpoints
            if (fa * fp > 0) {
                a = p;
                fa = fp;
            } else {
                b = p;
            }
        }

        // Step 7: Method failed to converge within maxIterations
        System.out.println("\nMethod failed to converge after " + maxIterations + " iterations.");
        input.close();
    }
}