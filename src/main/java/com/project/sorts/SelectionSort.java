package com.project.sorts;


public class SelectionSort<T extends Comparable<T>> extends AbstractSort<T> {
    public SelectionSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        selectionSort();
    }

    private void selectionSort() {
        int n = getLength();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].compareTo(arr[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i)
                swap(i, minIndex);
        }
    }
}
