package com.project.sorts;


public class InsertionSort<T extends Comparable<T>> extends AbstractSort<T> {
    public InsertionSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        sort(0, getLength() - 1);
    }


    public void sort(int left, int right) {
        if (isEmptyOrSingleElement()) return;
        insertionSort(left, right);
    }

    private void insertionSort(int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            T key = arr[i];
            int j = i - 1;
            while (j >= left && arr[j].compareTo(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}
