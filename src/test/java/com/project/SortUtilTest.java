package com.project;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

public class SortUtilTest<T extends Comparable<T>> {

    static Stream<Object[]> sortTestData() {
        return Stream.of(
                // {input, expected}
                new Object[]{new Integer[]{64, 34, 25, 12, 22, 11, 90}, new Integer[]{11, 12, 22, 25, 34, 64, 90}},
                new Object[]{new Integer[]{1, 2, 3, 4, 5}, new Integer[]{1, 2, 3, 4, 5}},
                new Object[]{new Integer[]{5, 4, 3, 2, 1}, new Integer[]{1, 2, 3, 4, 5}},
                new Object[]{new Integer[]{42}, new Integer[]{42}},
                new Object[]{new Integer[]{}, new Integer[]{}},
                new Object[]{new Integer[]{5, 2, 8, 2, 5, 1}, new Integer[]{1, 2, 2, 5, 5, 8}}
        );
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testBubbleSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new BubbleSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testShakerSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new ShakerSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testSelectionSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new SelectionSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testSelectionOptimizedSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new SelectionOptimizedSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testInsertionSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new InsertionSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testInsertionSortWithBinarySearch(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new InsertionSortWithBinarySearch<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testCycleSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new CycleSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testShellSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new ShellSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testQuickSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new QuickSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testDualPivotQuickSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new DualPivotQuickSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testIterativeQuickSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new IterativeQuickSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testMergeSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new MergeSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }


    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testTimSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new TimSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testHeapSort(T[] input, T[] expected) {
        T[] arr = input.clone(); // Clone to avoid modifying original test data
        new HeapSort<>(arr).sort();
        assertArrayEquals(expected, arr);
    }

    @ParameterizedTest
    @MethodSource("sortTestData")
    public void testCountingSort(Integer[] input, Integer[] expected) {
        Integer[] arr = input.clone();
        new CountingSort(arr).sort();
        assertArrayEquals(expected, arr);
    }
}