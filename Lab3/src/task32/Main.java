package task32;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        List<BigInteger> nums = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            nums.add(scanner.nextBigInteger());
        }

        RadixSort sorter = new RadixSort();
        sorter.sort(nums);

        // По условию каждое число выводится с новой строки
        for (BigInteger num : nums) {
            System.out.println(num);
        }
    }
}