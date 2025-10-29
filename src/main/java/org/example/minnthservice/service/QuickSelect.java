package org.example.minnthservice.service;

import java.util.List;
import java.util.Random;

/**
 * QuickSelect — реализация алгоритма быстрого выбора (QuickSelect)
 * для поиска k-го по величине элемента без полной сортировки массива.
 *
 * 🔹 Алгоритм:
 *   Основан на идее QuickSort — выбирается случайный "pivot" (опорный элемент),
 *   элементы делятся на меньше/больше него, и рекурсивно обрабатывается только
 *   нужная часть массива. Средняя временная сложность — O(n).
 *
 * 🔹 Источник алгоритма:
 *   Классическая реализация описана в книге:
 *   "Introduction to Algorithms" — Cormen, Leiserson, Rivest, Stein (CLRS),
 *   глава 9 — "Selection in Expected Linear Time".
 *
 * 🔹 Особенности реализации:
 *   - Работает с коллекцией List<Integer>, внутри использует массив int[].
 *   - Не использует библиотечные функции сортировки.
 *   - Случайный выбор pivot для уменьшения вероятности худшего случая O(n²).
 *
 * Версия: 1.0
 */

class QuickSelect {
    private static final Random rand = new Random();

    public static int select(List<Integer> nums, int k) {
        int[] arr = nums.stream().mapToInt(i -> i).toArray();
        return quickSelect(arr, 0, arr.length - 1, k);
    }

    private static int quickSelect(int[] arr, int left, int right, int k) {
        if (left == right) return arr[left];

        int pivotIndex = left + rand.nextInt(right - left + 1);
        pivotIndex = partition(arr, left, right, pivotIndex);

        if (k == pivotIndex) return arr[k];
        else if (k < pivotIndex) return quickSelect(arr, left, pivotIndex - 1, k);
        else return quickSelect(arr, pivotIndex + 1, right, k);
    }

    private static int partition(int[] arr, int left, int right, int pivotIndex) {
        int pivotValue = arr[pivotIndex];
        swap(arr, pivotIndex, right);
        int store = left;
        for (int i = left; i < right; i++) {
            if (arr[i] < pivotValue) {
                swap(arr, store, i);
                store++;
            }
        }
        swap(arr, right, store);
        return store;
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

}
