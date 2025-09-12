package com.project.sorts;

public class CycleSort<T extends Comparable<T>> extends AbstractSort<T> {

    public CycleSort(T[] array) {
        super(array);
    }

    @Override
    public void sort() {
        if (isEmptyOrSingleElement()) return;
        cycleSort();
    }

    private void cycleSort() {
        int n = getLength();

        for (int cycleStart = 0; cycleStart < n - 1; cycleStart++) {
            T item = arr[cycleStart];
            int pos = cycleStart;

            for (int i = cycleStart + 1; i < n; i++)
                if (arr[i].compareTo(item) < 0) pos++;

            if (pos == cycleStart) continue;

            while (item.equals(arr[pos]))
                pos++;

            if (pos != cycleStart) {
                T temp = item;
                item = arr[pos];
                arr[pos] = temp;
            }

            while (pos != cycleStart) {
                pos = cycleStart;

                for (int i = cycleStart + 1; i < n; i++)
                    if (arr[i].compareTo(item) < 0) pos++;

                while (item.equals(arr[pos]))
                    pos++;

                if (!item.equals(arr[pos])) {
                    T temp = item;
                    item = arr[pos];
                    arr[pos] = temp;
                }
            }
        }
    }
}
