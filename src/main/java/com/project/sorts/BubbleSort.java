package com.project.sorts;


public class BubbleSort<T extends Comparable<T>> extends AbstractSort<T> {
    public BubbleSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        bubbleSort();
    }

    private void bubbleSort() {
        int n = getLength();

        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    swap(j, j + 1);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }
}
