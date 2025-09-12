package com.project.sorts;


public class InsertionSortWithBinarySearch<T extends Comparable<T>> extends AbstractSort<T> {
    public InsertionSortWithBinarySearch(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        insertionSortWithBinarySearch();
    }

    private void insertionSortWithBinarySearch() {
        int n = getLength();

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
