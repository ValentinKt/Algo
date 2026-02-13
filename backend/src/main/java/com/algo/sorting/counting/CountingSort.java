package com.algo.sorting.counting;

import com.algo.utils.IO;



import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/// # CountingSort
///
/// La classe CountingSort implémente l'algorithme de tri par comptage.
/// Le tri par comptage est un algorithme de tri non comparatif qui fonctionne
/// en comptant le nombre d'occurrences de chaque valeur distincte.
/// Il est particulièrement efficace lorsque la plage des valeurs n'est pas
/// significativement plus grande que le nombre d'éléments.
public class CountingSort {

    /// Méthode pour trier un tableau en utilisant le tri par comptage.
    /// 
    /// - **param** `array` le tableau d'entiers à trier (doit contenir des entiers non négatifs).
    public void countingSort(int[] array) {
        if (array == null || array.length == 0) return;

        System.out.println(colorize("Début du tri par comptage sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // Trouver la valeur maximale pour définir la taille du tableau de comptage
        var maxValue = Arrays.stream(array).max().orElse(0);
        System.out.println("La valeur maximale identifiée est : %d".formatted(maxValue));

        // Initialiser le tableau de comptage avec des zéros
        var countArray = new int[maxValue + 1];
        System.out.println("Création d'un tableau de comptage de taille %d".formatted(maxValue + 1));

        // 1. Stocker le compte de chaque élément du tableau d'entrée
        System.out.println(colorize("\nPhase 1 : Remplissage du tableau de comptage :", ANSI_YELLOW));
        for (var elementValue : array) {
            countArray[elementValue]++;
            System.out.println("  Valeur %d trouvée. État du comptage : %s".formatted(elementValue, Arrays.toString(countArray)));
        }

        // 2. Modifier le tableau de comptage pour qu'il contienne les positions cumulées
        System.out.println(colorize("\nPhase 2 : Calcul des positions cumulées :", ANSI_YELLOW));
        for (var valueIndex = 1; valueIndex <= maxValue; valueIndex++) {
            countArray[valueIndex] += countArray[valueIndex - 1];
            System.out.println("  Position cumulée pour les valeurs <= %d : %d".formatted(valueIndex, countArray[valueIndex]));
        }
        System.out.println("Tableau de comptage final (positions) : %s".formatted(Arrays.toString(countArray)));

        // 3. Construire le tableau de sortie trié
        var sortedOutput = new int[array.length];
        System.out.println(colorize("\nPhase 3 : Construction du tableau final trié :", ANSI_YELLOW));

        // Parcourir le tableau original de la fin vers le début pour maintenir la stabilité
        for (var sourceIndex = array.length - 1; sourceIndex >= 0; sourceIndex--) {
            var currentElement = array[sourceIndex];
            System.out.println(colorize("  Placement de %d (depuis l'index source %d)".formatted(currentElement, sourceIndex), ANSI_CYAN));
            
            // Placer l'élément à sa position correcte (index = cumul - 1)
            var targetPosition = countArray[currentElement] - 1;
            System.out.println("    -> Position cible calculée : %d".formatted(targetPosition));
            sortedOutput[targetPosition] = currentElement;
            
            // Décrémenter le compteur pour la prochaine occurrence de la même valeur
            countArray[currentElement]--;
            System.out.println(colorize("    Tableau de sortie partiel : %s".formatted(Arrays.toString(sortedOutput)), ANSI_GREEN));
        }

        // Copier le tableau trié dans le tableau original
        System.arraycopy(sortedOutput, 0, array, 0, array.length);

        System.out.println(colorize("\nTri par comptage terminé. Tableau final : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    /// Point d'entrée pour tester l'algorithme de tri par comptage.
    void main() {
        var countingSorter = new CountingSort();
        var numbersToSort = new int[]{4, 2, 2, 8, 3, 3, 1};
        countingSorter.countingSort(numbersToSort);
    }
}
