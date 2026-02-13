package com.algo.model;

import java.util.Map;

/// # AlgorithmStep
///
/// Représente l'état d'un algorithme à une étape donnée pour la visualisation.
public record AlgorithmStep(
    String algorithmId,
    int stepNumber,
    String description,
    Map<String, Object> state,
    String type // "ARRAY", "GRID", "TREE", etc.
) {}
