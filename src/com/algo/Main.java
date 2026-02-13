package com.algo;

import com.algo.sorting.quick.QuickSort;
import java.util.Arrays;

/**
 * Point d'entrée principal de l'application.
 * Cette classe permet de tester les différents algorithmes implémentés
 * dans le projet Algo.
 */
public class Main {
    /**
     * Méthode principale qui exécute les tests.
     * 
     * @param args arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        // Préparation d'un jeu de données de test
        var numbersToTest = new int[]{10, 7, 8, 9, 1, 5};
        
        System.out.println("Test de QuickSort via Main...");
        System.out.println("Tableau avant tri : " + Arrays.toString(numbersToTest));

        // Initialisation et exécution de l'algorithme QuickSort
        var quickSorter = new QuickSort();
        quickSorter.sort(numbersToTest, 0, numbersToTest.length - 1);

        // Affichage du résultat final
        System.out.println("Tableau après tri : " + Arrays.toString(numbersToTest));
    }
}
