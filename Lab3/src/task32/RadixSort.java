package task32;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RadixSort implements Sorting<BigInteger> {
    @Override
    public void sort(List<BigInteger> nums) {
        if (nums == null || nums.size() <= 1) {
            return;
        }

        int d = 20; // По условию числа 20-разрядные
        BigInteger ten = BigInteger.TEN;
        BigInteger divisor = BigInteger.ONE; // 1, 10, 100, 1000...

        for (int step = 0; step < d; step++) {
            countingSortByDigit(nums, divisor, ten);
            divisor = divisor.multiply(ten);
        }
    }

    private void countingSortByDigit(List<BigInteger> nums, BigInteger divisor, BigInteger ten) {
        int n = nums.size();
        int[] count = new int[10]; // Цифры от 0 до 9
        List<BigInteger> output = new ArrayList<>(Collections.nCopies(n, BigInteger.ZERO));

        // считаем, сколько чисел имеют каждую цифру в текущем разряде
        for (BigInteger num : nums) {
            int digit = num.divide(divisor).mod(ten).intValue();
            count[digit]++;
        }

        //  префиксные суммы получаем
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // справа-налево идем для сохрнанеиня стабильности
        for (int i = n - 1; i >= 0; i--) {
            BigInteger num = nums.get(i);
            int digit = num.divide(divisor).mod(ten).intValue();
            output.set(count[digit] - 1, num);
            count[digit]--;
        }

        // копируем в исходный список
        for (int i = 0; i < n; i++) {
            nums.set(i, output.get(i));
        }
    }
}