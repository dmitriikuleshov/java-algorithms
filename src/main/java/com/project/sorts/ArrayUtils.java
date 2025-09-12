package com.project.sorts;


public class ArrayUtils<T> {
    private T[] array;

    public ArrayUtils(T[] array) {
        this.array = array;
    }

    public void swap(int index1, int index2) throws IllegalArgumentException {
        if (array == null || index1 < 0 || index1 >= array.length ||
        index2 < 0 || index2 >= array.length) {
            throw new IllegalArgumentException("Invalid indices or null array");
        }
        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    public boolean isEmptyOrSingleElement() {
        return array == null || array.length <= 1;
    }

    public void setArray(T[] array) {
        this.array = array;
    }
}
