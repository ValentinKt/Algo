# Règles du Projet - Algo Java

Ce document définit les standards et les procédures obligatoires pour le développement de ce projet d'algorithmes.

## 1. Qualité du Code et Validation
Après chaque modification de code, les étapes suivantes doivent être respectées :
- **Vérification Statique** : Utiliser `GetDiagnostics` pour s'assurer qu'aucune erreur de compilation ou avertissement n'est introduit.
- **Java 25 Standards** : 
  - Utiliser les commentaires triple-slash (`///`) avec support Markdown pour la documentation.
  - Privilégier les méthodes `main` d'instance (`void main()`) au lieu des méthodes statiques traditionnelles.
  - Utiliser `var` pour l'inférence de type locale quand cela améliore la lisibilité.

## 2. Documentation (README.md)
Chaque algorithme doit avoir un fichier `README.md` contenant :
- Une **Description** claire de l'algorithme.
- Un diagramme **Mermaid** illustrant le flux logique.
- Un **Pseudo-code** précis (vérifier les bornes des boucles pour éviter les erreurs d'index).
- Une section **Complexité** (Temporelle et Spatiale).

## 3. Gestion des Commits (Git)
Les messages de commit doivent suivre les conventions suivantes :
- `feat: Implement [feature name]` : Nouvelles fonctionnalités ou algorithmes.
- `fix: Fix [bug description]` : Corrections de bugs (ex: bornes de boucles).
- `refactor: Refactor [component name]` : Améliorations de code sans changement fonctionnel.
- `docs: Update documentation for [component name]` : Changements dans les README ou commentaires.
- `chore: [short description]` : Tâches de maintenance.

## 4. Visualisation
- Utiliser systématiquement [ColorUtils.java](file:///Users/valentin/IdeaProjects/Algo/src/com/algo/utils/ColorUtils.java) pour coloriser la sortie console lors des démonstrations d'algorithmes afin de faciliter le suivi des étapes.

## 5. Commandes de Build (Note)
*Note : Le projet est actuellement structuré comme un projet IntelliJ simple. Si un gestionnaire comme npm ou Maven est ajouté, les commandes de lint/test devront être configurées ici.*
