package com.project.sorts;

public class QuickSort<T extends Comparable<T>> extends AbstractSort<T> {

    public QuickSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        quickSort(0, getLength() - 1);
    }

    private void quickSort(int low, int high) {
        if (low >= high) return;
        int pivot = partition(low, high);
        quickSort(low, pivot - 1);
        quickSort(pivot + 1, high);
    }

    private int partition(int low, int high) {
        int pivotIndex = low + (high - low) / 2;
        swap(pivotIndex, high);
        int pivotIndexCounter = low;
        int iterator = low;
        while (iterator < high) {
            if (arr[iterator].compareTo(arr[high]) <= 0)
                swap(iterator++, pivotIndexCounter++);
            else iterator++;
        }
        swap(pivotIndexCounter, high);
        return pivotIndexCounter;
    }
}
