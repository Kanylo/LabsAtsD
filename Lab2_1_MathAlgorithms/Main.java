package Lab2_1_MathAlgorithms;

import java.util.Scanner;

public class Main {

    // ==========================================
    // Part 1: Integration of f(x) = e^x / (x^2 + x + 12)
    // ==========================================
    public static double fIntegration(double x) {
        return Math.exp(x) / (x * x + x + 12);
    }

    public static void runIntegration() {
        double a = 1.0;
        double b = 2.0;
        double h = 0.2;
        int n = (int) Math.round((b - a) / h);

        System.out.println("--- Numerical Integration ---");
        System.out.printf("Function: f(x) = e^x / (x^2 + x + 12) on [%.1f, %.1f], h = %.2f\n\n", a, b, h);

        // Rectangles Methods (Left, Right, Midpoint)
        double leftRect = 0.0;
        double rightRect = 0.0;
        double midRect = 0.0;
        for (int i = 0; i < n; i++) {
            leftRect += fIntegration(a + i * h);
            rightRect += fIntegration(a + (i + 1) * h);
            midRect += fIntegration(a + (i + 0.5) * h);
        }
        leftRect *= h;
        rightRect *= h;
        midRect *= h;

        // Trapezoidal Method
        double trapezoidal = (fIntegration(a) + fIntegration(b)) / 2.0;
        for (int i = 1; i < n; i++) {
            trapezoidal += fIntegration(a + i * h);
        }
        trapezoidal *= h;

        // Simpson's (Parabolas) Method
        double simpson = fIntegration(a) + fIntegration(b);
        for (int i = 1; i < n; i++) {
            if (i % 2 == 0) {
                simpson += 2.0 * fIntegration(a + i * h);
            } else {
                simpson += 4.0 * fIntegration(a + i * h);
            }
        }
        simpson = (simpson * h) / 3.0;

        System.out.printf("Left Rectangles:  %.8f\n", leftRect);
        System.out.printf("Right Rectangles: %.8f\n", rightRect);
        System.out.printf("Midpoint Rect:    %.8f\n", midRect);
        System.out.printf("Trapezoidal:      %.8f\n", trapezoidal);
        System.out.printf("Simpson's Method: %.8f\n", simpson);
    }

    // ==========================================
    // Part 2: Algebraic Equation Solvers
    // ==========================================
    
    // Exact requested function: x * e^(-x) - 4 = 0
    public static double fRequested(double x) {
        return x * Math.exp(-x) - 4.0;
    }
    public static double dfRequested(double x) {
        return Math.exp(-x) * (1.0 - x);
    }

    // Alternative test function that converges: x * e^x - 4 = 0
    public static double fTest(double x) {
        return x * Math.exp(x) - 4.0;
    }
    public static double dfTest(double x) {
        return Math.exp(x) * (x + 1.0);
    }

    public static void runEquationSolvers(Scanner scanner) {
        System.out.println("\n--- Algebraic Equation Solvers ---");
        System.out.println("Requested equation: x * e^(-x) - 4 = 0");
        System.out.println("Note: Since x * e^(-x) <= 1/e (approx 0.368), this function has no real roots.");
        System.out.println("We will test both this equation AND a solvable test equation: x * e^x - 4 = 0 on [0, 2]\n");

        double left = 0.0;
        double right = 2.0;

        System.out.print("Enter interval left boundary (default 0.0): ");
        if (scanner.hasNextDouble()) left = scanner.nextDouble();
        System.out.print("Enter interval right boundary (default 2.0): ");
        if (scanner.hasNextDouble()) right = scanner.nextDouble();

        System.out.println("\n--- Running on Solvable Equation: x * e^x - 4 = 0 ---");
        solve(left, right, false);

        System.out.println("\n--- Running on Requested Equation: x * e^(-x) - 4 = 0 ---");
        solve(left, right, true);
    }

    private static void solve(double a, double b, boolean isRequested) {
        double eps = 1e-6;
        int maxIter = 100;

        // Bisection
        double bisectRoot = Double.NaN;
        int bisectIters = 0;
        double low = a, high = b;
        double fL = isRequested ? fRequested(low) : fTest(low);
        double fH = isRequested ? fRequested(high) : fTest(high);

        if (fL * fH > 0) {
            System.out.println("Bisection Method: f(a) and f(b) must have opposite signs. No root guaranteed.");
        } else {
            for (int i = 0; i < maxIter; i++) {
                bisectIters++;
                double mid = (low + high) / 2.0;
                double fM = isRequested ? fRequested(mid) : fTest(mid);
                if (Math.abs(fM) < eps || (high - low) / 2.0 < eps) {
                    bisectRoot = mid;
                    break;
                }
                if (fL * fM < 0) {
                    high = mid;
                } else {
                    low = mid;
                    fL = fM;
                }
            }
            System.out.printf("Bisection Root:  %-12.6f (%d iterations)\n", bisectRoot, bisectIters);
        }

        // Newton (Tangent)
        double newtonRoot = Double.NaN;
        int newtonIters = 0;
        double x0 = (a + b) / 2.0; // Initial guess
        for (int i = 0; i < maxIter; i++) {
            newtonIters++;
            double fx = isRequested ? fRequested(x0) : fTest(x0);
            double dfx = isRequested ? dfRequested(x0) : dfTest(x0);
            if (Math.abs(dfx) < 1e-12) {
                break;
            }
            double x1 = x0 - fx / dfx;
            if (Math.abs(x1 - x0) < eps) {
                newtonRoot = x1;
                break;
            }
            x0 = x1;
        }
        System.out.printf("Newton Root:     %-12.6f (%d iterations)\n", newtonRoot, newtonIters);

        // Secant (Chords)
        double secantRoot = Double.NaN;
        int secantIters = 0;
        double xPrev = a;
        double xCurr = b;
        for (int i = 0; i < maxIter; i++) {
            secantIters++;
            double fPrev = isRequested ? fRequested(xPrev) : fTest(xPrev);
            double fCurr = isRequested ? fRequested(xCurr) : fTest(xCurr);
            if (Math.abs(fCurr - fPrev) < 1e-12) {
                break;
            }
            double xNext = xCurr - fCurr * (xCurr - xPrev) / (fCurr - fPrev);
            if (Math.abs(xNext - xCurr) < eps) {
                secantRoot = xNext;
                break;
            }
            xPrev = xCurr;
            xCurr = xNext;
        }
        System.out.printf("Secant Root:     %-12.6f (%d iterations)\n", secantRoot, secantIters);
    }

    // ==========================================
    // Part 3: Runge-Kutta 4th Order for dy/dx = (x^2 - 1) / y^2
    // ==========================================
    public static double dy_dx(double x, double y) {
        if (y == 0.0) {
            return 0.0; // avoid division by zero
        }
        return (x * x - 1.0) / (y * y);
    }

    public static void runRungeKutta(Scanner scanner) {
        System.out.println("\n--- Runge-Kutta 4th Order ODE Solver ---");
        System.out.println("Equation: dy/dx = (x^2 - 1) / y^2");

        double x0 = 0.0;
        double y0 = 1.0;
        double xEnd = 1.0;
        double h = 0.1;

        System.out.print("Enter initial x0 (default 0.0): ");
        if (scanner.hasNextDouble()) x0 = scanner.nextDouble();
        System.out.print("Enter initial y0 (default 1.0): ");
        if (scanner.hasNextDouble()) y0 = scanner.nextDouble();
        System.out.print("Enter target xEnd (default 1.0): ");
        if (scanner.hasNextDouble()) xEnd = scanner.nextDouble();
        System.out.print("Enter step size h (default 0.1): ");
        if (scanner.hasNextDouble()) h = scanner.nextDouble();

        System.out.printf("\nSolving ODE with x0 = %.2f, y0 = %.2f, target xEnd = %.2f, step h = %.3f\n", x0, y0, xEnd, h);
        System.out.println("+---------+---------+");
        System.out.println("|    x    |    y    |");
        System.out.println("+---------+---------+");

        double x = x0;
        double y = y0;
        System.out.printf("| %7.4f | %7.4f |\n", x, y);

        int steps = (int) Math.round((xEnd - x0) / h);
        for (int i = 0; i < steps; i++) {
            double k1 = h * dy_dx(x, y);
            double k2 = h * dy_dx(x + h / 2.0, y + k1 / 2.0);
            double k3 = h * dy_dx(x + h / 2.0, y + k2 / 2.0);
            double k4 = h * dy_dx(x + h, y + k3);

            y = y + (k1 + 2.0 * k2 + 2.0 * k3 + k4) / 6.0;
            x = x + h;

            System.out.printf("| %7.4f | %7.4f |\n", x, y);
        }
        System.out.println("+---------+---------+");
    }

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("=== Lab 2.1: Numerical Mathematics & Algorithms ===");
        System.out.println("====================================================\n");

        runIntegration();

        Scanner scanner = new Scanner(System.in);
        runEquationSolvers(scanner);
        runRungeKutta(scanner);

        scanner.close();
    }
}
