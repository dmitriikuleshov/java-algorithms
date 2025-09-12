package com.project;


public class InsertionSort<T extends Comparable<T>> extends AbstractSort<T> {
    public InsertionSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        insertionSort();
    }

    private void insertionSort() {
        int n = getLength();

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
