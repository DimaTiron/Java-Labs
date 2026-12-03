package task33;

import java.util.List;

public class GenericInsertionSort<T extends Comparable<? super T>> implements Sorting<T> {
    @Override
    public void sort(List<T> nums) {
        if (nums == null || nums.size() <= 1) {
            return;
        }

        for (int i = 1; i < nums.size(); i++) {
            int j = i;
            while (j > 0 && nums.get(j - 1).compareTo(nums.get(j)) > 0) {
                T temp = nums.get(j - 1);
                nums.set(j - 1, nums.get(j));
                nums.set(j, temp);
                j--;
            }
        }
    }
}
