package com.project.sorts;


public class SelectionOptimizedSort<T extends Comparable<T>> extends AbstractSort<T> {
    public SelectionOptimizedSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        selectionOptimizedSort();
    }

    private void selectionOptimizedSort() {
        int n = getLength();

        int left = 0, right = n - 1;

        while (left < right) {
            int minIndex = left, maxIndex = right;
            for (int i = left; i <= right; i++) {
                if (arr[i].compareTo(arr[minIndex]) < 0) minIndex = i;
                if (arr[i].compareTo(arr[maxIndex]) > 0) maxIndex = i;
            }
            if (minIndex != left) {
                swap(minIndex, left);
                if (maxIndex == left)
                    maxIndex = minIndex;
            }
            if (maxIndex != right)
                swap(maxIndex, right);
            left++;
            right--;
        }
    }
}
