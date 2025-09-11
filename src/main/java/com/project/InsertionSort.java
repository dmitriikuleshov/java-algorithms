package com.project;


public class InsertionSort<T extends Comparable<T>> implements Sort {
    ArrayUtils<T> arrayUtils;
    private final T[] arr;
    private final int n;

    public InsertionSort(T[] array) {
        arr = array;
        n = arr.length;
        arrayUtils = new ArrayUtils<>(arr);
    }

    @Override
    public void sort() {
        if (arrayUtils.isEmptyOrSingleElement()) return;

        for (int i = 1; i < n; i++) {
            T key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].compareTo(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}
