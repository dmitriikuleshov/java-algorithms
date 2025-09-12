package com.project.sorts;

import java.util.Arrays;

public class CountingSort extends AbstractSort<Integer> {

    public CountingSort(Integer[] array) {
        super(array);
    }

    public void sort() {
        if (isEmptyOrSingleElement()) return;
        countingSort();
    }

    private void countingSort() {
        int min = Arrays.stream(arr).min(Integer::compareTo).orElse(0);
        int max = Arrays.stream(arr).max(Integer::compareTo).orElse(Integer.MAX_VALUE);
        int range = max - min + 1;
        int[] countArray = new int[range];
        for (int value : arr) {
            countArray[value - min]++;
        }

        for (int i = 1; i < range; i++) {
            countArray[i] += countArray[i - 1];
        }

        Integer[] output = new Integer[range];
        for (int i = getLength() - 1; i >= 0; i--) {
            int current = arr[i];
            int positionInArray = countArray[current - min] - 1;
            output[positionInArray] = current;
            countArray[current - min]--;
        }

        System.arraycopy(output, 0, arr, 0, getLength());
    }
}
