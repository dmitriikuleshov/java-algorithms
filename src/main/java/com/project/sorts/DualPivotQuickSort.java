package com.project.sorts;

public class DualPivotQuickSort<T extends Comparable<T>> extends AbstractSort<T> {
    public record Pivot(int left, int right) {}

    public DualPivotQuickSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        dualPivotQuickSort(0, getLength() - 1);
    }

    private void dualPivotQuickSort(int low, int high) {
        if (low >= high) return;
        Pivot pivot = partition(low, high);
        dualPivotQuickSort(low, pivot.left() - 1);
        dualPivotQuickSort(pivot.left() + 1, pivot.right() - 1);
        dualPivotQuickSort(pivot.right() + 1, high);
    }

    private Pivot partition(int low, int high) {
        if (arr[low].compareTo(arr[high]) > 0) swap(low, high);

        int leftPivotIndex = low + 1;
        int rightPivotIndex = high - 1;

        int iterator = low + 1;
        while (iterator <= rightPivotIndex) {
            if (arr[iterator].compareTo(arr[low]) < 0)
                swap(iterator++, leftPivotIndex++);
            else if (arr[iterator].compareTo(arr[high]) > 0)
                swap(iterator, rightPivotIndex--);
            else iterator++;
        }

        swap(low, --leftPivotIndex);
        swap(high, ++rightPivotIndex);
        return new Pivot(leftPivotIndex, rightPivotIndex);
    }
}
