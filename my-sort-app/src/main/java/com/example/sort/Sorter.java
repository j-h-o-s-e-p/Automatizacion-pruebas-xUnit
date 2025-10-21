package com.example.sort;

import java.util.Arrays;

public class Sorter {

    public int[] bubbleSort(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("La lista no puede ser nula");
        }

        int n = numbers.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return numbers;
    }

}
