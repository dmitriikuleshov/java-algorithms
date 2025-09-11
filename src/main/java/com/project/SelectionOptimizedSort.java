package com.project;


public class SelectionOptimizedSort<T extends Comparable<T>> implements Sort {
    ArrayUtils<T> arrayUtils;
    private final T[] arr;
    private final int n;

    public SelectionOptimizedSort(T[] array) {
        arr = array;
        n = arr.length;
        arrayUtils = new ArrayUtils<>(arr);
    }

    @Override
    public void sort() {
        if (arrayUtils.isEmptyOrSingleElement()) return;

        int left = 0, right = n - 1;

        while (left < right) {
            int minIndex = left, maxIndex = right;
            for (int i = left; i <= right; i++) {
                if (arr[i].compareTo(arr[minIndex]) < 0) minIndex = i;
                if (arr[i].compareTo(arr[maxIndex]) > 0) maxIndex = i;
            }
            if (minIndex != left) {
                arrayUtils.swap(minIndex, left);
                if (maxIndex == left)
                    maxIndex = minIndex;
            }
            if (maxIndex != right)
                arrayUtils.swap(maxIndex, right);
            left++;
            right--;
        }
    }
}
