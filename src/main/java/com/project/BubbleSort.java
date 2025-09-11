package com.project;


public class BubbleSort<T extends Comparable<T>> implements Sort {
    ArrayUtils<T> arrayUtils;
    private final T[] arr;
    private final int n;

    public BubbleSort(T[] array) {
        arr = array;
        n = arr.length;
        arrayUtils = new ArrayUtils<>(arr);
    }

    @Override
    public void sort() {
        if (arrayUtils.isEmptyOrSingleElement()) return;

        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    arrayUtils.swap(j, j + 1);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }
}
