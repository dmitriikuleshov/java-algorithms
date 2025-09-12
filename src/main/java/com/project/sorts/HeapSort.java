package com.project.sorts;

public class HeapSort<T extends Comparable<T>> extends AbstractSort<T> {
    public HeapSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        heapSort();
    }

    private void heapSort() {
        buildMaxHeap();
        for(int i = getLength() - 1; i > 0; i--) {
            swap(0, i);
            heapify(0, i);
        }
    }

    private void buildMaxHeap() {
        for (int i = getLength() / 2 - 1; i >= 0; i--) {
            heapify(i, getLength());
        }
    }

    private void heapify(int rootIndex, int heapSize) {
        int largest = rootIndex;
        int leftChild = 2 * rootIndex + 1;
        int rightChild = 2* rootIndex + 2;

        if (leftChild < heapSize && arr[leftChild].compareTo(arr[largest]) > 0)
            largest = leftChild;

        if (rightChild < heapSize && arr[rightChild].compareTo(arr[largest]) > 0)
            largest = rightChild;

        if (largest != rootIndex) {
            swap(rootIndex, largest);
            heapify(largest, heapSize);
        }
    }
}
