package com.project;


public class ShakerSort<T extends Comparable<T>> implements Sort {
    ArrayUtils<T> arrayUtils;
    private final T[] arr;
    private final int n;

    public ShakerSort(T[] array) {
        arr = array;
        n = arr.length;
        arrayUtils = new ArrayUtils<>(arr);
    }

    @Override
    public void sort() {
        if (arrayUtils.isEmptyOrSingleElement()) return;

        int left = 0, right = n - 1;
        boolean swapped = true;
        while (left <= right && swapped) {
            swapped = false;
            for (int j = left; j < right; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    arrayUtils.swap(j, j + 1);
                    swapped = true;
                }

            }
            right--;
            for (int j = right; j > left; j--) {
                if (arr[j].compareTo(arr[j - 1]) < 0) {
                    arrayUtils.swap(j, j - 1);
                    swapped = true;
                }
            }
            left++;
        }
    }
}
