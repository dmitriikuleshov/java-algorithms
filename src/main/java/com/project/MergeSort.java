package com.project;
import java.util.Arrays;

public class MergeSort<T extends Comparable<T>> extends AbstractSort<T> {
    public MergeSort(T[] arr) {
        super(arr);
    }

    public void sort() {
        if (isEmptyOrSingleElement()) return;

        T[] temp = (T[]) Arrays.copyOf(arr, getLength());
        mergeSort(0, getLength() - 1, temp);
    }

    private void mergeSort(int left, int right, T[] temp) {
        if (left >= right) return;

        int mid = left + (right - left) / 2;

        mergeSort(left, mid, temp);
        mergeSort(mid+ 1, right, temp);
        merge(left, mid, right, temp);
    }

    private void merge(int left, int mid, int right, T[] temp) {
        System.arraycopy(arr, left, temp, left, right - left + 1);
        int leftSubarrayIndex = left;
        int rightSubarrayIndex = mid + 1;
        int mainArrayIndex = left;

        while (leftSubarrayIndex <= mid && rightSubarrayIndex <= right) {
            if (temp[leftSubarrayIndex].compareTo(temp[rightSubarrayIndex]) <= 0)
                arr[mainArrayIndex++] = temp[leftSubarrayIndex++];
            else arr[mainArrayIndex++] = temp[rightSubarrayIndex++];
        }

        while (leftSubarrayIndex <= mid)
            arr[mainArrayIndex++] = temp[leftSubarrayIndex++];
    }
}
