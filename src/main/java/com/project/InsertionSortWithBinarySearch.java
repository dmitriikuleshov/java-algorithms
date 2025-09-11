package com.project;


public class InsertionSortWithBinarySearch<T extends Comparable<T>> implements Sort {
    ArrayUtils<T> arrayUtils;
    private final T[] arr;
    private final int n;

    public InsertionSortWithBinarySearch(T[] array) {
        arr = array;
        n = arr.length;
        arrayUtils = new ArrayUtils<>(arr);
    }

    @Override
    public void sort() {
        if (arrayUtils.isEmptyOrSingleElement()) return;

        for (int i = 1; i < n; i++) {
            T key = arr[i];
            int left = 0, right = i - 1, pos = i;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                int cmp = key.compareTo(arr[mid]);

                if (cmp == 0) {
                    pos = mid + 1;
                    break;
                } else if (cmp < 0) {
                    pos = mid;
                    right = mid - 1;
                } else {
                    pos = mid + 1;
                    left = mid + 1;
                }
            }

            if (i == pos) continue;

            for (int j = i; j > pos; j--)
                arr[j] = arr[j - 1];
            arr[pos] = key;
        }
    }
}
