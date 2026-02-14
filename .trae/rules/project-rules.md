# Règles du Projet - Algo Java

Ce document définit les standards et les procédures obligatoires pour le développement de ce projet d'algorithmes.

## 1. Utilisation Prioritaire du MCP (Model Context Protocol)

Avant d'entreprendre toute action complexe, l'assistant doit systématiquement :

- **Vérifier les MCP disponibles** : Utiliser les outils spécialisés (`mcp-helper`, `mcp-skill`, etc.) pour optimiser l'accès aux ressources externes, la manipulation de fichiers ou l'interaction avec le système.
- **Documentation et Recherche** : Privilégier les serveurs MCP dédiés (comme `mcp-tailwindcss-server` pour le style ou des serveurs de recherche documentaire) pour obtenir des informations précises et à jour.
- **Automatisation** : Utiliser le MCP pour automatiser les tâches répétitives (commits Git, création de structures de fichiers, etc.) dès que possible.

## 2. Qualité du Code et Validation

Après chaque modification de code, les étapes suivantes doivent être respectées :
  **Vérification Statique** : Utiliser `GetDiagnostics` pour s'assurer qu'aucune erreur de compilation ou avertissement n'est introduit.
  **Java 25 Standards** :
    - Utiliser les commentaires triple-slash (`///`) avec support Markdown pour la documentation.
    - Privilégier les méthodes `main` d'instance (`void main()`) au lieu des méthodes statiques traditionnelles.
    - Utiliser `var` pour l'inférence de type locale quand cela améliore la lisibilité.
    - **IO Utility** : Utiliser systématiquement [IO.java](file:///Users/valentin/IdeaProjects/Algo/src/com/algo/utils/IO.java) (`IO.println`, `IO.print`) à la place de `System.out` pour toutes les sorties console.

## 3. Documentation (README.md)

Chaque algorithme doit avoir un fichier `README.md` contenant :

- Une **Description** claire de l'algorithme.
- Un diagramme **Mermaid** illustrant le flux logique.
- Un **Pseudo-code** précis (vérifier les bornes des boucles pour éviter les erreurs d'index).
- Une section **Complexité** (Temporelle et Spatiale).

## 4. Gestion des Commits (Git)

Utiliser le serveur MCP Git pour committer après chaque changement significatif avec les conventions suivantes :

- `feat: Implement [feature name]`
- `fix: Fix [bug description]`
- `refactor: Refactor [component name]`
- `docs: Update documentation for [component name]`
- `chore: [short description]`

## 5. Visualisation

- Use mui-mcp for react project
- Use tailwindcss-server mcp for project containing tailwindcss. Always use tailwindcss version 4 with @tailwindcss/vite
- Use shadcn mcp for project containing shadcn-ui components
- Use mui-mcp for project containing mui-ui components
- Use angular-cli mcp for project containing angular-ui components
- Use the SKIIL.md : `mcp-skill`  containing all mcp that you must use.
- Use the SKIIL.md : `java-expert`  in order to use best practices of Java 25.
