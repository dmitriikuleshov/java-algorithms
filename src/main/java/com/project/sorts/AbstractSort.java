package com.project.sorts;

public abstract class AbstractSort<T extends Comparable<T>> {
    protected T[] arr;
    private final ArrayUtils<T> arrayUtils;

    public AbstractSort(T[] array) {
        this.arr = array;
        this.arrayUtils = new ArrayUtils<>(arr);
    }

    protected boolean isEmptyOrSingleElement() {
        return arrayUtils.isEmptyOrSingleElement();
    }

    protected void swap(int index1, int index2) {
        arrayUtils.swap(index1, index2);
    }

    protected T at(int index) {
        return arr[index];
    }

    protected int getLength() {
        return arr.length;
    }

    public abstract void sort();
}
