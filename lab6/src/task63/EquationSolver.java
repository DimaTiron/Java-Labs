package task63;

import java.util.Locale;
import java.util.Scanner;

public class EquationSolver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        double a = sc.nextDouble();

        double left = 1.0;
        double right = Math.sqrt(a) + 1.0;

        // 100 итераций гарантируют точность намного выше 1e-6 и не зависят от погрешности double
        for (int i = 0; i < 100; i++) {
            double mid = left + (right - left) / 2.0;
            if (f(mid) < a) {
                left = mid;
            } else {
                right = mid;
            }
        }

        System.out.printf(Locale.US, "%.6f%n", left);
    }

    private static double f(double x) {
        return x * x - x + Math.sqrt(x);
    }
}
