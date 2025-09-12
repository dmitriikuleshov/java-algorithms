package com.project;
import javax.swing.text.html.Option;
import java.util.Arrays;
import java.util.Optional;

public class MergeSort<T extends Comparable<T>> extends AbstractSort<T> {

    private final T[] temp;

    public MergeSort(T[] arr) {
        super(arr);
        temp = (T[]) Arrays.copyOf(arr, getLength());
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        sort(0, getLength() - 1);
    }


    public void sort(int left, int right) throws IllegalArgumentException {
        if (isEmptyOrSingleElement()) return;
        if (left >= getLength() || right >= getLength() || left >= right)
            throw new IllegalArgumentException("Invalid indices");

        mergeSort(left, right);
    }

    public void mergeSort(int left, int right) {
        if (left >= right) return;

        int mid = left + (right - left) / 2;

        mergeSort(left, mid);
        mergeSort(mid+ 1, right);
        merge(left, mid, right);
    }

    public void merge(int left, int mid, int right) {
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
