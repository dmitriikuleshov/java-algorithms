package com.project.sorts;


public class ShakerSort<T extends Comparable<T>> extends AbstractSort<T> {
    public ShakerSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        shakerSort();

    }

    private void shakerSort() {
        int n = getLength();

        int left = 0, right = n - 1;
        boolean swapped = true;
        while (left <= right && swapped) {
            swapped = false;
            for (int j = left; j < right; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    swap(j, j + 1);
                    swapped = true;
                }

            }
            right--;
            for (int j = right; j > left; j--) {
                if (arr[j].compareTo(arr[j - 1]) < 0) {
                    swap(j, j - 1);
                    swapped = true;
                }
            }
            left++;
        }
    }
}
