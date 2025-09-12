package com.project;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

public class SortUtilTest<T extends Comparable<T>> {

    // Test data provider for both sort methods
    static Stream<Object[]> sortTestData() {
        return Stream.of(
                // {input, expected}
                new Object[]{new Integer[]{64, 34, 25, 12, 22, 11, 90}, new Integer[]{11, 12, 22, 25, 34, 64, 90}},
                new Object[]{new Integer[]{1, 2, 3, 4, 5}, new Integer[]{1, 2, 3, 4, 5}},
                new Object[]{new Integer[]{5, 4, 3, 2, 1}, new Integer[]{1, 2, 3, 4, 5}},
                new Object[]{new Integer[]{42}, new Integer[]{42}},
                new Object[]{new Integer[]{}, new Integer[]{}},
                new Object[]{new Integer[]{5, 2, 8, 2, 5, 1}, new Integer[]{1, 2, 2, 5, 5, 8}},
                new Object[]{new String[]{"banana", "apple", "cherry"}, new String[]{"apple", "banana", "cherry"}}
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


//    @ParameterizedTest
//    @MethodSource("sortTestData")
//    public <T extends Comparable<T>> void testShakerSort(T[] input, T[] expected) {
//        T[] arr = input.clone(); // Clone to avoid modifying original test data
//        SortUtil.shakerSort(arr);
//        assertArrayEquals(expected, arr);
//    }
//
//    @ParameterizedTest
//    @MethodSource("sortTestData")
//    public <T extends Comparable<T>> void testSelectionSort(T[] input, T[] expected) {
//        T[] arr = input.clone(); // Clone to avoid modifying original test data
//        SortUtil.selectionSort(arr);
//        assertArrayEquals(expected, arr);
//    }
//
//    @ParameterizedTest
//    @MethodSource("sortTestData")
//    public <T extends Comparable<T>> void testSelectionOptimizedSort(T[] input, T[] expected) {
//        T[] arr = input.clone(); // Clone to avoid modifying original test data
//        SortUtil.selectionOptimizedSort(arr);
//        assertArrayEquals(expected, arr);
//    }
//
//    @ParameterizedTest
//    @MethodSource("sortTestData")
//    public <T extends Comparable<T>> void testInsertionOptimizedSort(T[] input, T[] expected) {
//        T[] arr = input.clone(); // Clone to avoid modifying original test data
//        SortUtil.insertionSort(arr);
//        assertArrayEquals(expected, arr);
//    }
//
//    @ParameterizedTest
//    @MethodSource("sortTestData")
//    public <T extends Comparable<T>> void testInsertionBinaryOptimizedSort(T[] input, T[] expected) {
//        T[] arr = input.clone(); // Clone to avoid modifying original test data
//        SortUtil.insertionBinarySort(arr);
//        assertArrayEquals(expected, arr);
//    }
//
//    @ParameterizedTest
//    @MethodSource("sortTestData")
//    public <T extends Comparable<T>> void testCycleSort(T[] input, T[] expected) {
//        T[] arr = input.clone(); // Clone to avoid modifying original test data
//        SortUtil.cycleSort(arr);
//        assertArrayEquals(expected, arr);
//    }
//
//    @ParameterizedTest
//    @MethodSource("sortTestData")
//    public <T extends Comparable<T>> void testShellSort(T[] input, T[] expected) {
//        T[] arr = input.clone(); // Clone to avoid modifying original test data
//        SortUtil.shellSort(arr);
//        assertArrayEquals(expected, arr);
//    }
//
//    @ParameterizedTest
//    @MethodSource("sortTestData")
//    public <T extends Comparable<T>> void testShellSortRecursive(T[] input, T[] expected) {
//        T[] arr = input.clone(); // Clone to avoid modifying original test data
//        SortUtil.shellSortRecursive(arr);
//        assertArrayEquals(expected, arr);
//    }
}