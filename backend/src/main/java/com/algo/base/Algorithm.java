package com.algo.base;

import com.algo.model.AlgorithmStep;
import java.util.Map;
import java.util.function.Consumer;

/// # Algorithm
///
/// Interface de base pour tous les algorithmes.
/// Utilise les fonctionnalités modernes de Java 25.
public interface Algorithm {
    /// Identifiant unique de l'algorithme (ex: "bubble-sort").
    ///
    /// @return l'identifiant unique.
    String getId();

    /// Nom affichable de l'algorithme (ex: "Tri à bulles").
    ///
    /// @return le nom affichable.
    String getName();

    /// Description de l'algorithme.
    ///
    /// @return la description.
    String getDescription();

    /// Catégorie de l'algorithme (ex: "SORTING", "SEARCHING").
    ///
    /// @return la catégorie.
    String getCategory();

    /// Exécute l'algorithme avec les paramètres fournis.
    ///
    /// @param params Map des paramètres d'entrée.
    /// @return Résultat de l'exécution (optionnel).
    default Object execute(Map<String, Object> params) {
        return execute(params, step -> {});
    }

    /// Exécute l'algorithme avec un listener pour la visualisation en temps réel.
    ///
    /// @param params Map des paramètres d'entrée.
    /// @param stepListener Callback appelé à chaque étape significative.
    /// @return Résultat de l'exécution (optionnel).
    Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener);
}
