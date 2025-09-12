package com.project.sorts;

public class TimSort<T extends Comparable<T>> extends AbstractSort<T> {

    private static final int MIN_RUN_SIZE = 4;

    public TimSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        timSort();
    }

    public void timSort() {
        int n = getLength();
        for (int start = 0; start < n; start += MIN_RUN_SIZE) {
            int end = Math.min((start + MIN_RUN_SIZE - 1), (n - 1));
            new InsertionSort<>(arr).sort(start, end);
        }

        for (int runSize = MIN_RUN_SIZE; runSize < n; runSize *= 2) {
            for (int left = 0; left < n; left += 2 * runSize) {
                int mid = left + runSize - 1;
                int right = Math.min((left + 2 * runSize - 1), (n - 1));
                if (mid < right) new MergeSort<>(arr).merge(left, mid, right);
            }
        }
    }
}
