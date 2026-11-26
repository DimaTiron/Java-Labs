package task31;

import java.util.List;

public class CountingSort implements Sorting<Integer> {
    @Override
    public void sort(List<Integer> nums) {
        if (nums == null || nums.size() <= 1) {
            return;
        }

        // всего 128 возможных чисел
        int[] count = new int[128];

        //  Подсчитываем частоту каждого числа
        for (int num : nums) {
            count[num]++;
        }

        // 2. перезапсиываем исходный список отсорт. значениями
        int index = 0;
        for (int val = 0; val < count.length; val++) {
            while (count[val] > 0) {
                nums.set(index, val);
                index++;
                count[val]--;
            }
        }
    }
}