package com.project.sorts;

import java.util.Stack;

public class IterativeQuickSort<T extends Comparable<T>> extends AbstractSort<T> {
    public IterativeQuickSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        quickSortIterative();
    }

    private void quickSortIterative() {
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        stack.push(getLength() - 1);

        while (!stack.isEmpty()) {
            int high = stack.pop();
            int low = stack.pop();
            if (low < high) {
                int pivotIndex = partition(low, high);

                if (pivotIndex - 1 > low) {
                    stack.push(low);
                    stack.push(pivotIndex - 1);
                }

                if (pivotIndex + 1 < high) {
                    stack.push(pivotIndex + 1);
                    stack.push(high);
                }
            }
        }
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
