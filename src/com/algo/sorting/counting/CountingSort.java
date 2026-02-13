package com.algo.sorting.counting;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe CountingSort implémente l'algorithme de tri par comptage.
 */
public class CountingSort {

    /**
     * Méthode pour trier un tableau en utilisant le tri par comptage.
     * @param array le tableau d'entiers à trier.
     */
    public void countingSort(int[] array) {
        if (array == null || array.length == 0) return;

        System.out.println(colorize("Début du tri par comptage sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        var maxValue = Arrays.stream(array).max().orElse(0);
        System.out.println("La valeur maximale dans le tableau est : %d".formatted(maxValue));

        var countArray = new int[maxValue + 1];
        System.out.println("Création d'un tableau de comptage de taille %d".formatted(maxValue + 1));

        System.out.println(colorize("\nRemplissage du tableau de comptage :", ANSI_YELLOW));
        for (var elementValue : array) {
            countArray[elementValue]++;
            System.out.println("  L'élément %d est trouvé. Tableau de comptage : %s".formatted(elementValue, Arrays.toString(countArray)));
        }

        System.out.println(colorize("\nModification du tableau de comptage pour avoir les positions cumulées :", ANSI_YELLOW));
        for (var valueIndex = 1; valueIndex <= maxValue; valueIndex++) {
            countArray[valueIndex] += countArray[valueIndex - 1];
            System.out.println("  Position cumulative pour les éléments <= %d : %d".formatted(valueIndex, countArray[valueIndex]));
        }
        System.out.println("Tableau de comptage modifié : %s".formatted(Arrays.toString(countArray)));

        var sortedOutput = new int[array.length];
        System.out.println(colorize("\nConstruction du tableau de sortie :", ANSI_YELLOW));

        for (var sourceIndex = array.length - 1; sourceIndex >= 0; sourceIndex--) {
            var currentElement = array[sourceIndex];
            System.out.println(colorize("  Traitement de l'élément %d du tableau original (de la fin vers le début).".formatted(currentElement), ANSI_CYAN));
            System.out.println("    La position de %d dans le tableau de sortie est %d".formatted(currentElement, countArray[currentElement] - 1));
            sortedOutput[countArray[currentElement] - 1] = currentElement;
            countArray[currentElement]--;
            System.out.println(colorize("    Tableau de sortie après placement : %s".formatted(Arrays.toString(sortedOutput)), ANSI_GREEN));
            System.out.println("    Tableau de comptage après décrémentation : %s".formatted(Arrays.toString(countArray)));
        }

        System.arraycopy(sortedOutput, 0, array, 0, array.length);

        System.out.println(colorize("\nTri par comptage terminé. Tableau trié : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var countingSorter = new CountingSort();
        var numbersToSort = new int[]{4, 2, 2, 8, 3, 3, 1};
        countingSorter.countingSort(numbersToSort);
    }
}
