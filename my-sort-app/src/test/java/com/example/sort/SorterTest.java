package com.example.sort;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para el método bubbleSort de la clase Sorter.
 * Framework: JUnit 5
 * Cada test representa un escenario de entrada diferente.
 */
public class SorterTest {

    private Sorter sorter;

    @BeforeEach
    void setUp() {
        sorter = new Sorter();
    }

    @Test
    void testBubbleSort_EmptyListOrSingleElement() {
        // Caso 1: Lista vacía
        int[] empty = {};
        assertArrayEquals(new int[]{}, sorter.bubbleSort(empty));

        // Caso 2: Lista con un solo elemento
        int[] single = {7};
        assertArrayEquals(new int[]{7}, sorter.bubbleSort(single));
    }

    @Test
    void testBubbleSort_AlreadySortedList() {
        // Caso 3: Lista ya ordenada
        int[] input = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        assertArrayEquals(expected, sorter.bubbleSort(input));
    }

    @Test
    void testBubbleSort_PartiallyUnorderedList() {
        // Caso 4: Lista parcialmente desordenada
        int[] input = {5, 2, 9, 1, 5, 6};
        int[] expected = {1, 2, 5, 5, 6, 9};
        assertArrayEquals(expected, sorter.bubbleSort(input));
    }

    @Test
    void testBubbleSort_CompletelyReversedList() {
        // Caso 5: Lista completamente desordenada 
        int[] input = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};
        assertArrayEquals(expected, sorter.bubbleSort(input));
    }

    @Test
    void testBubbleSort_NullInput() {
        // Caso 6: Lista nula (espera excepción)
        assertThrows(IllegalArgumentException.class, () -> sorter.bubbleSort(null));
    }
}

