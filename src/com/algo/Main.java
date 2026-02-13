package com.algo;

import com.algo.sorting.quick.QuickSort;
import java.util.Arrays;

/**
 * Point d'entrée principal pour tester les algorithmes.
 */
public class Main {
    public static void main(String[] args) {
        var numbersToTest = new int[]{10, 7, 8, 9, 1, 5};
        System.out.println("Test de QuickSort via Main...");
        System.out.println("Tableau avant tri : " + Arrays.toString(numbersToTest));

        var quickSorter = new QuickSort();
        quickSorter.sort(numbersToTest, 0, numbersToTest.length - 1);

        System.out.println("Tableau après tri : " + Arrays.toString(numbersToTest));
    }
}
