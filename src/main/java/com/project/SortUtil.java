package com.project;

public class SortUtil {

    public static <T extends Comparable<T>> void swap(T[] arr, int index1, int index2) {
        T temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    public static <T extends Comparable<T>> int binarySearch(T[] arr, T target) {
        if (arr == null || target == null) return -1;

        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static <T extends Comparable<T>> void bubbleSort(T[] arr) {
        if (arr == null || arr.length <= 1) return;

        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0){
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }

            if (!swapped) break;
        }
    }

    public static <T extends Comparable<T>> void shakerSort(T[] arr) {
        if (arr == null || arr.length <= 1) return;

        int left = 0, right = arr.length - 1;
        boolean swapped = true;

        while (left <= right && swapped) {

            swapped = false;

            for (int j = left; j < right; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }

            right--;

            for (int j = right; j > left; j--) {
                if (arr[j].compareTo(arr[j - 1]) < 0) {
                    swap(arr, j, j - 1);
                    swapped = true;
                }
            }

            left++;
        }
    }

    public static <T extends Comparable<T>> void selectionSort(T[] arr) {
        if (arr == null || arr.length <= 1) return;

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j].compareTo(arr[minIndex]) < 0)
                    minIndex = j;
            }

            if (minIndex != i)
                swap(arr, i, minIndex);
        }
    }

    public static <T extends Comparable<T>> void selectionOptimizedSort(T[] arr) {
        if (arr == null || arr.length <= 1) return;

        int left = 0, right = arr.length - 1;

        while (left < right) {
            int minIndex = left, maxIndex = right;

            for (int i = left; i <= right; i++) {
                if (arr[i].compareTo(arr[minIndex]) < 0) minIndex = i;
                if (arr[i].compareTo(arr[maxIndex]) > 0) maxIndex = i;
            }

            if (minIndex != left) {
                swap(arr, left, minIndex);
                if (maxIndex == left)
                    maxIndex = minIndex;
            }

            if (maxIndex != right)
                swap(arr, right, maxIndex);

            left++;
            right--;
        }
    }

    public static <T extends Comparable<T>> void insertionSort(T[] arr) {
        if (arr == null || arr.length <= 1) return;

        int n = arr.length;

        for (int i = 1; i < n; i++) {
            T key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].compareTo(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    public static <T extends Comparable<T>> void insertionBinarySort(T[] arr) {
        if (arr == null || arr.length <= 1) return;

        int n = arr.length;

        for (int i = 1; i < n; i++) {

            T key = arr[i];


            int left = 0, right = i - 1, pos = i;

            while (left <= right) {
                int mid = left + (right - left) / 2;
                int cmp = key.compareTo(arr[mid]);

                if (cmp == 0) {
                    pos = mid + 1;
                    break;
                } else if (cmp < 0) {
                    right = mid - 1;
                    pos = mid;
                } else {
                    left = mid + 1;
                    pos = mid + 1;
                }
            }

            if (i != pos) {
                for (int j = i; j > pos; j--)
                    arr[j] = arr[j - 1];
                arr[pos] = key;
            }
        }
    }

    // Sorting with minimal writes
    public static <T extends Comparable<T>> void cycleSort(T[] arr) {
        if (arr == null || arr.length <= 1) return;

        int n = arr.length;

        for (int cycleStart = 0; cycleStart < n - 1; cycleStart++) {
            T item = arr[cycleStart];
            int pos = cycleStart;

            for (int i = cycleStart + 1; i < n; i++) {
                if (arr[i].compareTo(item) < 0)
                    pos++;
            }

            if (pos == cycleStart)
                continue;

            while (item.equals(arr[pos]))
                pos++;

            if (pos != cycleStart) {
                T temp = item;
                item = arr[pos];
                arr[pos] = temp;
            }

            while (pos != cycleStart) {
                pos = cycleStart;

                for (int i = cycleStart + 1; i < n; i++) {
                    if (arr[i].compareTo(item) < 0)
                        pos++;
                }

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

    public static void shellSort(int[] arr) {

    }

    public static void gnomeSort(int[] arr) {

    }


    public static void quickSort(int[] arr) {

    }

    public static void mergeSort(int[] arr) {

    }

    public static void heapSort(int[] arr) {

    }

    public static void introSort(int[] arr) {

    }

    public static void timSort(int[] arr) {

    }

    public static void countingSort(int[] arr) {

    }

    public static void radixSort(int[] arr) {

    }

    public static void bucketSort(int[] arr) {

    }
}
