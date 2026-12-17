package task62;

import java.util.Scanner;

public class Diplomas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long w = sc.nextLong();
        long h = sc.nextLong();

        long left = Math.max(w, h);
        long right = Math.max(w, h) * n;

        while (left < right) {
            long mid = left + (right - left) / 2;
            if (canFit(mid, n, w, h)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(left);
    }

    private static boolean canFit(long side, long n, long w, long h) {
        long cols = side / w;
        long rows = side / h;
        if (cols == 0 || rows == 0) {
            return false;
        }
        // Защита от переполнения long при умножении cols * rows
        return cols >= (n + rows - 1) / rows;
    }
}
