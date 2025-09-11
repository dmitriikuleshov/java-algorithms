package com.project;


public class SelectionSort<T extends Comparable<T>> implements Sort {
    ArrayUtils<T> arrayUtils;
    private final T[] arr;
    private final int n;

    public SelectionSort(T[] array) {
        arr = array;
        n = arr.length;
        arrayUtils = new ArrayUtils<>(arr);
    }

    @Override
    public void sort() {
        if (arrayUtils.isEmptyOrSingleElement()) return;


        for (int i = 0; i < n; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].compareTo(arr[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i)
                arrayUtils.swap(i, minIndex);
        }
    }
}
