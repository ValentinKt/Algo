package com.algo.sorting.merge;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe MergeSort implémente l'algorithme de tri fusion.
 */
public class MergeSort {

    void merge(int[] array, int leftIndex, int middleIndex, int rightIndex) {
        var leftSize = middleIndex - leftIndex + 1;
        var rightSize = rightIndex - middleIndex;

        System.out.println(colorize("\nFusion des sous-tableaux : %s et %s".formatted(
                Arrays.toString(Arrays.copyOfRange(array, leftIndex, middleIndex + 1)),
                Arrays.toString(Arrays.copyOfRange(array, middleIndex + 1, rightIndex + 1))), ANSI_YELLOW));

        var leftSubArray = new int[leftSize];
        var rightSubArray = new int[rightSize];

        System.arraycopy(array, leftIndex, leftSubArray, 0, leftSize);
        System.arraycopy(array, middleIndex + 1, rightSubArray, 0, rightSize);

        System.out.println(colorize("  Sous-tableau gauche : %s".formatted(Arrays.toString(leftSubArray)), ANSI_CYAN));
        System.out.println(colorize("  Sous-tableau droit : %s".formatted(Arrays.toString(rightSubArray)), ANSI_CYAN));

        var leftPointer = 0;
        var rightPointer = 0;
        var mergedPointer = leftIndex;

        while (leftPointer < leftSize && rightPointer < rightSize) {
            System.out.println(colorize("  Comparaison de %d (gauche) et %d (droit)".formatted(leftSubArray[leftPointer], rightSubArray[rightPointer]), ANSI_PURPLE));
            if (leftSubArray[leftPointer] <= rightSubArray[rightPointer]) {
                System.out.println("    -> %d est plus petit ou égal, on l'ajoute au tableau fusionné.".formatted(leftSubArray[leftPointer]));
                array[mergedPointer] = leftSubArray[leftPointer++];
            } else {
                System.out.println("    -> %d est plus petit, on l'ajoute au tableau fusionné.".formatted(rightSubArray[rightPointer]));
                array[mergedPointer] = rightSubArray[rightPointer++];
            }
            mergedPointer++;
            System.out.println(colorize("  État actuel du tableau fusionné (partiel) : %s".formatted(Arrays.toString(Arrays.copyOfRange(array, leftIndex, mergedPointer))), ANSI_GREEN));
        }

        while (leftPointer < leftSize) {
            array[mergedPointer++] = leftSubArray[leftPointer++];
        }

        while (rightPointer < rightSize) {
            array[mergedPointer++] = rightSubArray[rightPointer++];
        }
        System.out.println(colorize("Sous-tableaux fusionnés : %s".formatted(Arrays.toString(Arrays.copyOfRange(array, leftIndex, rightIndex + 1))), ANSI_GREEN));
    }

    public void sort(int[] array, int leftIndex, int rightIndex) {
        if (leftIndex < rightIndex) {
            var middleIndex = leftIndex + (rightIndex - leftIndex) / 2;

            System.out.println(colorize("Division du tableau : %s en deux moitiés à l'index %d".formatted(
                    Arrays.toString(Arrays.copyOfRange(array, leftIndex, rightIndex + 1)), middleIndex), ANSI_BLUE));

            sort(array, leftIndex, middleIndex);
            sort(array, middleIndex + 1, rightIndex);

            merge(array, leftIndex, middleIndex, rightIndex);
        }
    }

    public static void main(String[] args) {
        var numbers = new int[]{12, 11, 13, 5, 6, 7};
        System.out.println("Tableau initial : " + Arrays.toString(numbers));

        var mergeSorter = new MergeSort();
        mergeSorter.sort(numbers, 0, numbers.length - 1);

        System.out.println("\nTableau trié : " + Arrays.toString(numbers));
    }
}
