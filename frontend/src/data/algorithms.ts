export interface Algorithm {
  id: string;
  name: string;
  category: 'Sorting' | 'Searching' | 'Backtracking';
  description: string;
  complexity: {
    time: string;
    space: string;
  };
  pseudoCode: string;
  mermaid?: string;
}

export const ALGORITHMS: Algorithm[] = [
  // Sorting
  {
    id: 'bubble-sort',
    name: 'Tri à bulles (Bubble Sort)',
    category: 'Sorting',
    description: "L'un des algorithmes de tri les plus simples. Il fonctionne en parcourant la liste de manière répétée et en comparant chaque paire d'éléments adjacents, en les échangeant s'ils sont dans le mauvais ordre. Ce processus se poursuit jusqu'à ce que les éléments les plus grands 'remontent' comme des bulles vers la fin de la liste. Bien que facile à comprendre, sa complexité quadratique le rend inefficace pour les grands ensembles de données.",
    complexity: {
      time: 'O(n²)',
      space: 'O(1)',
    },
    pseudoCode: `procedure bubbleSort(list)
  n = length(list)
  for i from 0 to n-2
    for j from 0 to n-i-2
      if list[j] > list[j+1]
        swap(list[j], list[j+1])
      end if
    end for
  end for
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Parcourir de i = 0 à n-2"]
    B --> C["Parcourir de j = 0 à n-i-2"]
    C --> D{"T[j] > T[j+1] ?"}
    D -- "Oui" --> E["Échanger T[j] et T[j+1]"]
    E --> F["Continuer"]
    D -- "Non" --> F
    F --> G{"Fin boucle j ?"}
    G -- "Non" --> C
    G -- "Oui" --> H{"Fin boucle i ?"}
    H -- "Non" --> B
    H -- "Oui" --> I["Fin"]`
  },
  {
    id: 'counting-sort',
    name: 'Tri par comptage (Counting Sort)',
    category: 'Sorting',
    description: "Un algorithme de tri non comparatif extrêmement rapide lorsque l'étendue des valeurs est connue et limitée. Au lieu de comparer les éléments entre eux, il compte le nombre d'occurrences de chaque valeur unique. Ces comptes sont ensuite utilisés pour calculer la position finale de chaque élément dans le tableau de sortie. Sa force réside dans sa complexité linéaire, mais il nécessite un espace mémoire proportionnel à la valeur maximale présente dans le tableau.",
    complexity: {
      time: 'O(n + k)',
      space: 'O(n + k)',
    },
    pseudoCode: `procedure countingSort(array)
  max = findMax(array)
  count = new array of size (max + 1)
  output = new array of size (length(array))
  
  for each x in array
    count[x]++
    
  for i from 1 to max
    count[i] += count[i-1]
    
  for i from length(array)-1 down to 0
    output[count[array[i]] - 1] = array[i]
    count[array[i]]--
    
  return output
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Trouver la valeur maximale K"]
    B --> C["Initialiser tableau de comptage de taille K+1 à 0"]
    C --> D["Parcourir tableau d'entrée"]
    D --> E["Incrémenter comptage pour chaque valeur"]
    E --> F{"Fin du tableau ?"}
    F -- "Non" --> D
    F -- "Oui" --> G["Reconstruire le tableau d'entrée"]
    G --> H["Parcourir tableau de comptage"]
    H --> I["Placer les éléments selon leur fréquence"]
    I --> J{"Fin du comptage ?"}
    J -- "Non" --> H
    J -- "Oui" --> K["Fin"]`
  },
  {
    id: 'heap-sort',
    name: 'Tri par tas (Heap Sort)',
    category: 'Sorting',
    description: "Un algorithme de tri par comparaison basé sur la structure de données de tas binaire (Binary Heap). Il transforme d'abord le tableau en un tas maximum (Max-Heap), où l'élément racine est toujours le plus grand. Il échange ensuite la racine avec le dernier élément du tas, réduit la taille du tas et 'répare' la structure pour maintenir la propriété de tas. Ce processus est répété jusqu'à ce que tout le tableau soit trié. Il garantit une performance constante en O(n log n) tout en triant sur place (in-place).",
    complexity: {
      time: 'O(n log n)',
      space: 'O(1)',
    },
    pseudoCode: `procedure heapify(array, n, i)
  max = i
  left = 2*i + 1
  right = 2*i + 2
  if left < n and array[left] > array[max] then max = left
  if right < n and array[right] > array[max] then max = right
  if max != i
    swap(array[i], array[max])
    heapify(array, n, max)
  end if
end procedure

procedure heapSort(array)
  n = length(array)
  for i from n/2 - 1 down to 0
    heapify(array, n, i)
  for i from n-1 down to 1
    swap(array[0], array[i])
    heapify(array, i, 0)
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Construire un Max-Heap à partir du tableau"]
    B --> C["Prendre le dernier index i = n-1"]
    C --> D["Échanger racine index 0 avec index i"]
    D --> E["Réduire taille du tas de 1"]
    E --> F["Appliquer Heapify sur la racine"]
    F --> G{"i > 0 ?"}
    G -- "Oui" --> H["i = i - 1"]
    H --> D
    G -- "Non" --> I["Fin"]`
  },
  {
    id: 'insertion-sort',
    name: 'Tri par insertion (Insertion Sort)',
    category: 'Sorting',
    description: "Une méthode de tri intuitive qui construit le tableau final un élément à la fois, similairement à la façon dont on trie des cartes à jouer dans ses mains. Pour chaque nouvel élément, il parcourt la partie déjà triée du tableau et l'insère à sa position correcte. Il est particulièrement performant pour les petits tableaux ou les listes déjà presque triées, mais devient inefficace sur de grands volumes de données.",
    complexity: {
      time: 'O(n²)',
      space: 'O(1)',
    },
    pseudoCode: `procedure insertionSort(array)
  n = length(array)
  for i from 1 to n-1
    key = array[i]
    j = i - 1
    while j >= 0 and array[j] > key
      array[j+1] = array[j]
      j = j - 1
    end while
    array[j+1] = key
  end for
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Prendre l'élément index i = 1"]
    B --> C["Stocker valeur T[i] dans 'clé'"]
    C --> D["Prendre j = i - 1"]
    D --> E{"j >= 0 ET T[j] > clé ?"}
    E -- "Oui" --> F["Décaler T[j] vers T[j+1]"]
    F --> G["j = j - 1"]
    G --> E
    E -- "Non" --> H["Placer 'clé' à T[j+1]"]
    H --> I{"i < n-1 ?"}
    I -- "Oui" --> J["i = i + 1"]
    J --> C
    I -- "Non" --> K["Fin"]`
  },
  {
    id: 'merge-sort',
    name: 'Tri fusion (Merge Sort)',
    category: 'Sorting',
    description: "Un exemple classique d'algorithme 'Diviser pour régner' (Divide and Conquer). Il divise récursivement le tableau en deux moitiés jusqu'à obtenir des sous-tableaux d'un seul élément, puis les fusionne de manière ordonnée pour reconstruire le tableau complet. Cette approche garantit une complexité de O(n log n) dans tous les cas, ce qui en fait l'un des algorithmes les plus stables et prévisibles, bien qu'il nécessite un espace mémoire supplémentaire significatif pour la fusion.",
    complexity: {
      time: 'O(n log n)',
      space: 'O(n)',
    },
    pseudoCode: `procedure merge(array, l, m, r)
  n1 = m - l + 1
  n2 = r - m
  L = array[l..m], R = array[m+1..r]
  
  i = 0, j = 0, k = l
  while i < n1 and j < n2
    if L[i] <= R[j]
      array[k] = L[i], i++
    else
      array[k] = R[j], j++
    k++
  end while
  copy remaining elements of L and R
end procedure

procedure mergeSort(array, l, r)
  if l < r
    m = l + (r - l) / 2
    mergeSort(array, l, m)
    mergeSort(array, m + 1, r)
    merge(array, l, m, r)
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B{"Est-ce que début < fin ?"}
    B -- "Non" --> C["Retourner"]
    B -- "Oui" --> D["Calculer milieu = début + fin / 2"]
    D --> E["Appel récursif : triFusion gauche"]
    E --> F["Appel récursif : triFusion droite"]
    F --> G["Fusionner les deux moitiés triées"]
    G --> H["Fin"]`
  },
  {
    id: 'quick-sort',
    name: 'Tri rapide (Quick Sort)',
    category: 'Sorting',
    description: "Considéré comme l'un des algorithmes de tri les plus efficaces en pratique. Comme le tri fusion, il utilise la stratégie 'Diviser pour régner', mais il repose sur le choix d'un 'pivot'. Le tableau est partitionné de sorte que tous les éléments inférieurs au pivot se trouvent à sa gauche et tous les éléments supérieurs à sa droite. Sa performance réelle dépend fortement du choix du pivot, pouvant atteindre O(n²) dans le pire des cas, mais restant exceptionnellement rapide en moyenne (O(n log n)).",
    complexity: {
      time: 'O(n log n)',
      space: 'O(log n)',
    },
    pseudoCode: `procedure partition(array, low, high)
  pivot = array[high]
  i = low - 1
  for j from low to high - 1
    if array[j] < pivot
      i++
      swap(array[i], array[j])
  swap(array[i+1], array[high])
  return i + 1
end procedure

procedure quickSort(array, low, high)
  if low < high
    p = partition(array, low, high)
    quickSort(array, low, p - 1)
    quickSort(array, p + 1, high)
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B{"Est-ce que bas < haut ?"}
    B -- "Non" --> C["Retourner"]
    B -- "Oui" --> D["Choisir un Pivot"]
    D --> E["Partitionner le tableau"]
    E --> F["Pivot à sa place finale P"]
    F --> G["Appel récursif : triRapide segment gauche bas..P-1"]
    G --> H["Appel récursif : triRapide segment droit P+1..haut"]
    H --> I["Fin"]`
  },
  {
    id: 'radix-sort',
    name: 'Tri Radix (Radix Sort)',
    category: 'Sorting',
    description: "Un algorithme de tri non comparatif ingénieux qui traite les données par positions numériques (unités, dizaines, centaines, etc.). Il utilise généralement un tri stable sous-jacent (comme le tri par comptage) pour trier les nombres selon chaque chiffre, en commençant par le chiffre le moins significatif. Sa complexité dépend du nombre de chiffres (d) et de la base (b), ce qui le rend extrêmement efficace pour trier de grands ensembles d'entiers ou de chaînes de caractères.",
    complexity: {
      time: 'O(d * (n + b))',
      space: 'O(n + b)',
    },
    pseudoCode: `procedure radixSort(array)
  max = findMax(array)
  for exp = 1, 10, 100... while max/exp > 0
    countingSortByDigit(array, exp)
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Trouver la valeur maximale Max"]
    B --> C["Initialiser exposant exp = 1"]
    C --> D{"Max / exp > 0 ?"}
    D -- "Oui" --> E["Appliquer Tri par Comptage stable selon le chiffre à l'exposant exp"]
    E --> F["exp = exp * 10"]
    F --> D
    D -- "Non" --> G["Fin"]`
  },
  {
    id: 'selection-sort',
    name: 'Tri par sélection (Selection Sort)',
    category: 'Sorting',
    description: "Un algorithme simple qui divise le tableau en deux parties : une zone triée et une zone non triée. À chaque étape, il recherche l'élément le plus petit dans la zone non triée et l'échange avec le premier élément de cette zone, agrandissant ainsi la zone triée. Bien qu'il effectue le nombre minimal d'échanges possible (O(n)), sa complexité de comparaison reste toujours quadratique, même si le tableau est déjà trié.",
    complexity: {
      time: 'O(n²)',
      space: 'O(1)',
    },
    pseudoCode: `procedure selectionSort(array)
  n = length(array)
  for i from 0 to n-2
    minIdx = i
    for j from i+1 to n-1
      if array[j] < array[minIdx]
        minIdx = j
    swap(array[minIdx], array[i])
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Parcourir de i = 0 à n-2"]
    B --> C["Initialiser min_idx = i"]
    C --> D["Parcourir de j = i+1 à n-1"]
    D --> E{"T[j] < T[min_idx] ?"}
    E -- "Oui" --> F["min_idx = j"]
    F --> G["Continuer boucle j"]
    E -- "Non" --> G
    G --> H{"Fin boucle j ?"}
    H -- "Non" --> D
    H -- "Oui" --> I["Échanger T[i] et T[min_idx]"]
    I --> J{"Fin boucle i ?"}
    J -- "Non" --> B
    J -- "Oui" --> K["Fin"]`
  },
  {
    id: 'shell-sort',
    name: 'Tri de Shell (Shell Sort)',
    category: 'Sorting',
    description: "Une amélioration du tri par insertion qui permet d'échanger des éléments très éloignés les uns des autres. Il trie d'abord des sous-listes formées par des éléments espacés d'un certain 'gap', puis réduit progressivement cet intervalle jusqu'à finir par un tri par insertion classique (gap = 1). Cette stratégie permet aux éléments mal placés de se déplacer rapidement vers leur position finale, surpassant ainsi largement l'efficacité du tri par insertion standard pour les listes de taille moyenne.",
    complexity: {
      time: 'O(n log² n)',
      space: 'O(1)',
    },
    pseudoCode: `procedure shellSort(array)
  n = length(array)
  for gap = n/2 down to 1
    for i from gap to n-1
      temp = array[i]
      j = i
      while j >= gap and array[j - gap] > temp
        array[j] = array[j - gap]
        j -= gap
      array[j] = temp
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Initialiser gap = n/2"]
    B --> C{"gap > 0 ?"}
    C -- "Non" --> D["Fin"]
    C -- "Oui" --> E["Parcourir de i = gap à n-1"]
    E --> F["Stocker clé = T[i]"]
    F --> G["Initialiser j = i"]
    G --> H{"j >= gap ET T[j-gap] > clé ?"}
    H -- "Oui" --> I["T[j] = T[j-gap]"]
    I --> J["j = j - gap"]
    J --> H
    H -- "Non" --> K["T[j] = clé"]
    K --> L{"Fin boucle i ?"}
    L -- "Non" --> E
    L -- "Oui" --> M["gap = gap / 2"]
    M --> C`
  },
  {
    id: 'bucket-sort',
    name: 'Tri par seaux (Bucket Sort)',
    category: 'Sorting',
    description: "Un algorithme qui distribue les éléments dans plusieurs seaux (buckets) selon leur valeur, trie chaque seau séparément (souvent par insertion), puis concatène les seaux. Il est très efficace lorsque les données sont uniformément réparties.",
    complexity: {
      time: 'O(n + k)',
      space: 'O(n + k)',
    },
    pseudoCode: `procedure bucketSort(array, k)
  create k empty buckets
  for each x in array
    index = bucketIndex(x, k)
    add x to buckets[index]
  for each bucket in buckets
    sort(bucket)
  return concatenate(buckets)
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Créer k seaux vides"]
    B --> C["Distribuer chaque élément dans un seau"]
    C --> D["Trier chaque seau"]
    D --> E["Concaténer les seaux"]
    E --> F["Fin"]`
  },
  {
    id: 'gnome-sort',
    name: 'Tri de Gnome (Gnome Sort)',
    category: 'Sorting',
    description: "Un tri simple qui avance pas à pas et recule lorsqu'un ordre est incorrect. Il ressemble au tri par insertion mais s'exprime avec un seul index qui se déplace en avant ou en arrière.",
    complexity: {
      time: 'O(n²)',
      space: 'O(1)',
    },
    pseudoCode: `procedure gnomeSort(array)
  i = 1
  while i < length(array)
    if i == 0 or array[i] >= array[i-1]
      i = i + 1
    else
      swap(array[i], array[i-1])
      i = i - 1
  end while
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["i = 1"]
    B --> C{"i < n ?"}
    C -- "Non" --> H["Fin"]
    C -- "Oui" --> D{"i == 0 ou T[i] >= T[i-1] ?"}
    D -- "Oui" --> E["i = i + 1"]
    D -- "Non" --> F["Échanger T[i] et T[i-1]"]
    F --> G["i = i - 1"]
    E --> C
    G --> C`
  },
  {
    id: 'cocktail-sort',
    name: 'Tri Cocktail (Cocktail Shaker Sort)',
    category: 'Sorting',
    description: "Une variante du tri à bulles qui parcourt alternativement le tableau de gauche à droite puis de droite à gauche, ce qui permet de déplacer rapidement les petits éléments vers le début.",
    complexity: {
      time: 'O(n²)',
      space: 'O(1)',
    },
    pseudoCode: `procedure cocktailSort(array)
  start = 0
  end = length(array) - 1
  swapped = true
  while swapped
    swapped = false
    for i from start to end - 1
      if array[i] > array[i+1]
        swap(array[i], array[i+1])
        swapped = true
    end for
    if not swapped break
    swapped = false
    end = end - 1
    for i from end - 1 down to start
      if array[i] > array[i+1]
        swap(array[i], array[i+1])
        swapped = true
    end for
    start = start + 1
  end while
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["start = 0, end = n-1"]
    B --> C{"swapped ?"}
    C -- "Non" --> H["Fin"]
    C -- "Oui" --> D["Passage gauche -> droite"]
    D --> E["Passage droite -> gauche"]
    E --> F["Réduire intervalle"]
    F --> C`
  },
  {
    id: 'comb-sort',
    name: 'Tri Peigne (Comb Sort)',
    category: 'Sorting',
    description: "Une amélioration du tri à bulles qui compare des éléments éloignés d'un certain écart (gap) qui diminue progressivement, réduisant les petites valeurs éloignées plus vite.",
    complexity: {
      time: 'O(n²)',
      space: 'O(1)',
    },
    pseudoCode: `procedure combSort(array)
  gap = length(array)
  shrink = 1.3
  swapped = true
  while gap > 1 or swapped
    gap = floor(gap / shrink)
    if gap < 1 then gap = 1
    swapped = false
    for i from 0 to length(array) - gap - 1
      if array[i] > array[i + gap]
        swap(array[i], array[i + gap])
        swapped = true
    end for
  end while
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["gap = n"]
    B --> C{"gap > 1 ou swapped ?"}
    C -- "Non" --> H["Fin"]
    C -- "Oui" --> D["Réduire gap"]
    D --> E["Comparer éléments à distance gap"]
    E --> F{"Échanges ?"}
    F --> C`
  },
  {
    id: 'odd-even-sort',
    name: 'Tri Parité Impaire (Odd-Even Sort)',
    category: 'Sorting',
    description: "Un tri par phases alternées : il compare et échange d'abord les paires d'indices impairs, puis les paires d'indices pairs. Il répète jusqu'à ce qu'aucun échange ne soit nécessaire.",
    complexity: {
      time: 'O(n²)',
      space: 'O(1)',
    },
    pseudoCode: `procedure oddEvenSort(array)
  sorted = false
  while not sorted
    sorted = true
    for i from 1 to n-2 step 2
      if array[i] > array[i+1]
        swap(array[i], array[i+1])
        sorted = false
    for i from 0 to n-2 step 2
      if array[i] > array[i+1]
        swap(array[i], array[i+1])
        sorted = false
  end while
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Phase indices impairs"]
    B --> C["Phase indices pairs"]
    C --> D{"Échanges effectués ?"}
    D -- "Oui" --> B
    D -- "Non" --> E["Fin"]`
  },
  {
    id: 'cycle-sort',
    name: 'Tri Cycle (Cycle Sort)',
    category: 'Sorting',
    description: "Un tri in-place qui minimise le nombre d'écritures en plaçant chaque élément directement à sa position finale. Il est utile lorsque l'écriture en mémoire est coûteuse.",
    complexity: {
      time: 'O(n²)',
      space: 'O(1)',
    },
    pseudoCode: `procedure cycleSort(array)
  for cycleStart from 0 to n-2
    item = array[cycleStart]
    pos = cycleStart
    for i from cycleStart + 1 to n-1
      if array[i] < item then pos++
    if pos == cycleStart continue
    while item == array[pos] do pos++
    swap(item, array[pos])
    while pos != cycleStart
      pos = cycleStart
      for i from cycleStart + 1 to n-1
        if array[i] < item then pos++
      while item == array[pos] do pos++
      swap(item, array[pos])
  end for
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Choisir cycleStart"]
    B --> C["Calculer position finale"]
    C --> D{"Déjà en place ?"}
    D -- "Oui" --> B
    D -- "Non" --> E["Placer l'élément"]
    E --> F{"Cycle terminé ?"}
    F -- "Non" --> C
    F -- "Oui" --> B`
  },
  {
    id: 'tim-sort',
    name: 'Tri Tim (Tim Sort)',
    category: 'Sorting',
    description: "Un tri hybride stable qui combine tri par insertion et tri fusion. Il exploite les séquences déjà triées (runs) pour améliorer les performances et sert de base au tri des objets en Java.",
    complexity: {
      time: 'O(n log n)',
      space: 'O(n)',
    },
    pseudoCode: `procedure timSort(array)
  minRun = computeMinRun(length(array))
  for i from 0 to n-1 step minRun
    insertionSort(array, i, min(i + minRun - 1, n - 1))
  size = minRun
  while size < n
    for left from 0 to n-1 step 2*size
      mid = left + size - 1
      right = min(left + 2*size - 1, n - 1)
      merge(array, left, mid, right)
    size = size * 2
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Déterminer minRun"]
    B --> C["Trier chaque run par insertion"]
    C --> D["Fusionner les runs par tailles croissantes"]
    D --> E["Fin"]`
  },
  {
    id: 'pigeonhole-sort',
    name: 'Tri Pigeonhole (Pigeonhole Sort)',
    category: 'Sorting',
    description: "Un tri non comparatif qui place chaque valeur dans un 'trou' correspondant à sa position dans l'intervalle [min, max]. Il est efficace lorsque l'intervalle des valeurs est restreint.",
    complexity: {
      time: 'O(n + k)',
      space: 'O(n + k)',
    },
    pseudoCode: `procedure pigeonholeSort(array)
  min = findMin(array)
  max = findMax(array)
  size = max - min + 1
  holes = array of size filled with empty lists
  for each x in array
    holes[x - min].add(x)
  i = 0
  for h from 0 to size - 1
    while holes[h] not empty
      array[i] = removeFirst(holes[h])
      i++
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Trouver min et max"]
    B --> C["Créer les trous"]
    C --> D["Distribuer les éléments"]
    D --> E["Reconstruire le tableau"]
    E --> F["Fin"]`
  },
  {
    id: 'base-sort',
    name: 'Tri par Base (Base Sort)',
    category: 'Sorting',
    description: "Un tri qui traite les clés chiffre par chiffre selon une base fixe. Il applique un tri stable sur chaque position, ce qui le rend proche du tri radix mais paramétré par la base.",
    complexity: {
      time: 'O(d * (n + b))',
      space: 'O(n + b)',
    },
    pseudoCode: `procedure baseSort(array, base)
  max = findMax(array)
  for exp = 1; max/exp > 0; exp = exp * base
    stableDigitSort(array, exp, base)
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Choisir base b"]
    B --> C["exp = 1"]
    C --> D{"max / exp > 0 ?"}
    D -- "Oui" --> E["Tri stable selon exp"]
    E --> F["exp = exp * b"]
    F --> D
    D -- "Non" --> G["Fin"]`
  },

  // Searching
  {
    id: 'binary-search',
    name: 'Recherche binaire (Binary Search)',
    category: 'Searching',
    description: "Un algorithme de recherche ultra-rapide fonctionnant sur des listes déjà triées. Il utilise la technique 'Diviser pour régner' en comparant la cible avec l'élément central du tableau. Si les valeurs ne correspondent pas, la moitié dans laquelle la cible ne peut pas se trouver est éliminée, et la recherche continue sur la moitié restante. Sa complexité logarithmique permet de trouver un élément parmi un milliard en seulement 30 comparaisons environ.",
    complexity: {
      time: 'O(log n)',
      space: 'O(1)',
    },
    pseudoCode: `procedure binarySearch(list, target)
  low = 0
  high = length(list) - 1
  while low <= high
    mid = low + (high - low) / 2
    if list[mid] == target
      return mid
    else if list[mid] < target
      low = mid + 1
    else
      high = mid - 1
  end while
  return -1
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Initialiser Gauche = 0, Droite = N-1"]
    B --> C{"Gauche <= Droite?"}
    C -- "Non" --> D["Cible non trouvée"]
    C -- "Oui" --> E["Milieu = Gauche + Droite-Gauche / 2"]
    E --> F{"Tableau[Milieu] == Cible?"}
    F -- "Oui" --> G["Retourner Milieu"]
    F -- "Non" --> H{"Tableau[Milieu] < Cible?"}
    H -- "Oui" --> I["Gauche = Milieu + 1"]
    H -- "Non" --> J["Droite = Milieu - 1"]
    I --> C
    J --> C
    D --> K["Fin"]
    G --> K`
  },
  {
    id: 'jump-search',
    name: 'Recherche par sauts (Jump Search)',
    category: 'Searching',
    description: "Une alternative à la recherche binaire pour les tableaux triés. Au lieu de diviser le tableau par deux, il avance par bonds de taille fixe (généralement √n). Une fois qu'il a dépassé la valeur cible, il effectue une recherche linéaire en arrière dans le dernier bloc parcouru. Il offre un bon compromis entre la recherche linéaire et binaire, étant particulièrement utile lorsque le coût d'un saut en arrière est élevé ou sur certains systèmes de stockage.",
    complexity: {
      time: 'O(√n)',
      space: 'O(1)',
    },
    pseudoCode: `procedure jumpSearch(array, target)
  n = length(array)
  step = floor(sqrt(n))
  prev = 0
  while array[min(step, n)-1] < target
    prev = step
    step += floor(sqrt(n))
    if prev >= n return -1
  while array[prev] < target
    prev++
    if prev == min(step, n) return -1
  if array[prev] == target return prev
  return -1
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Sauter par blocs de taille m = √n"]
    B --> C{"Cible > T[m] ?"}
    C -- "Oui" --> D["Sauter au bloc suivant"]
    D --> C
    C -- "Non" --> E["Recherche linéaire dans le bloc"]
    E --> F{"Cible trouvée ?"}
    F -- "Oui" --> G["Retourner Index"]
    F -- "Non" --> H["Retourner -1"]
    G --> I["Fin"]
    H --> I`
  },
  {
    id: 'linear-search',
    name: 'Recherche linéaire (Linear Search)',
    category: 'Searching',
    description: "La méthode de recherche la plus basique et intuitive. Elle consiste à examiner chaque élément de la liste les uns après les autres, du début à la fin, jusqu'à trouver la cible ou avoir parcouru toute la liste. Bien qu'elle soit inefficace sur de grands volumes de données (O(n)), elle ne nécessite aucune organisation préalable (comme le tri) et reste la seule option possible pour les données non triées.",
    complexity: {
      time: 'O(n)',
      space: 'O(1)',
    },
    pseudoCode: `procedure linearSearch(array, target)
  for i from 0 to length(array)-1
    if array[i] == target
      return i
  return -1
end procedure`,
    mermaid: `graph TD
    A["Début"] --> B["Parcourir de i = 0 à n-1"]
    B --> C{"T[i] == Cible ?"}
    C -- "Oui" --> D["Retourner i"]
    C -- "Non" --> E["Continuer"]
    E --> F{"Fin du tableau ?"}
    F -- "Non" --> B
    F -- "Oui" --> G["Retourner -1"]
    D --> H["Fin"]
    G --> H`
  },

  // Backtracking
  {
    id: 'graph-coloring',
    name: 'Coloration de Graphe (Graph Coloring)',
    category: 'Backtracking',
    description: "Un problème classique de théorie des graphes qui consiste à attribuer une couleur à chaque sommet d'un graphe de telle sorte que deux sommets adjacents n'aient jamais la même couleur. L'objectif est souvent de trouver le nombre minimal de couleurs nécessaires. En utilisant le backtracking, l'algorithme tente d'attribuer une couleur à un sommet, puis passe récursivement au suivant, revenant sur ses choix s'il rencontre une impasse.",
    complexity: {
      time: 'O(M^V)',
      space: 'O(V)',
    },
    pseudoCode: `procedure isSafe(v, c, graph, colors)
  for each neighbor of v
    if colors[neighbor] == c return false
  return true

procedure solve(v, m, graph, colors)
  if v == numVertices return true
  for c from 1 to m
    if isSafe(v, c, graph, colors)
      colors[v] = c
      if solve(v + 1, m, graph, colors) return true
      colors[v] = 0 // backtrack
  return false`,
    mermaid: `graph TD
    A["Début"] --> B["Initialiser les couleurs à 0"]
    B --> C{"Tous les sommets colorés ?"}
    C -- "Oui" --> D["Retourner Succès"]
    C -- "Non" --> E["Prendre le sommet suivant v"]
    E --> F["Essayer couleur c de 1 à m"]
    F --> G{"Couleur c est-elle valide pour v ?"}
    G -- "Oui" --> H["Assigner couleur c à v"]
    H --> I["Appel récursif pour v+1"]
    I -- "Succès" --> D
    I -- "Échec" --> J["Réinitialiser couleur de v - Backtrack"]
    J --> K{"Toutes couleurs essayées ?"}
    G -- "Non" --> K
    K -- "Non" --> F
    K -- "Oui" --> L["Retourner Échec"]`
  },
  {
    id: 'knights-tour',
    name: 'Tour du Cavalier (Knight\'s Tour)',
    category: 'Backtracking',
    description: "Un puzzle mathématique consistant à déplacer un cavalier sur un échiquier de telle sorte qu'il visite chaque case exactement une fois. C'est un cas particulier de chemin hamiltonien. L'algorithme explore les chemins possibles par récursion et utilise le backtracking pour explorer d'autres options lorsqu'un cavalier se retrouve bloqué sans avoir visité toutes les cases. Sa complexité est exponentielle, ce qui rend le problème difficile pour de grands échiquiers.",
    complexity: {
      time: 'O(8^(N*N))',
      space: 'O(N²)',
    },
    pseudoCode: `procedure solve(x, y, moveCount, board)
  if moveCount == N * N return true
  for each possible knight move (dx, dy)
    nx = x + dx, ny = y + dy
    if isSafe(nx, ny, board)
      board[nx][ny] = moveCount
      if solve(nx, ny, moveCount + 1, board) return true
      board[nx][ny] = -1 // backtrack
  return false`,
    mermaid: `graph TD
    A["Début"] --> B["Placer le cavalier en [0,0]"]
    B --> C["Compteur de mouvements k = 1"]
    C --> D{"k == n*n ?"}
    D -- "Oui" --> E["Retourner Succès"]
    D -- "Non" --> F["Essayer les 8 mouvements possibles"]
    F --> G{"Mouvement valide ?"}
    G -- "Oui" --> H["Marquer la case avec k"]
    H --> I["Appel récursif pour k + 1"]
    I -- "Succès" --> E
    I -- "Échec" --> J["Démousser la case - Backtrack"]
    J --> K{"Plus de mouvements ?"}
    G -- "Non" --> K
    K -- "Non" --> F
    K -- "Oui" --> L["Retourner Échec"]`
  },
  {
    id: 'rat-in-a-maze',
    name: 'Rat dans un Labyrinthe (Rat in a Maze)',
    category: 'Backtracking',
    description: "Un problème classique de recherche de chemin où un 'rat' doit trouver une sortie dans un labyrinthe représenté par une grille, dont certaines cases sont bloquées. L'algorithme tente d'avancer dans les directions permises et marque son chemin. S'il atteint un cul-de-sac, il revient en arrière (backtrack) pour essayer une autre direction. C'est une excellente illustration de la recherche en profondeur (Depth-First Search) avec gestion d'état.",
    complexity: {
      time: 'O(2^(N*N))',
      space: 'O(N²)',
    },
    pseudoCode: `procedure solve(x, y, maze, solution)
  if x, y is destination
    solution[x][y] = 1
    return true
  if isSafe(x, y, maze)
    solution[x][y] = 1
    if solve(x + 1, y, maze, solution) return true
    if solve(x, y + 1, maze, solution) return true
    solution[x][y] = 0 // backtrack
  return false`,
    mermaid: `graph TD
    A["Début"] --> B["Position actuelle [x,y] = [0,0]"]
    B --> C{"Est-ce la destination [n-1,n-1] ?"}
    C -- "Oui" --> D["Retourner Succès"]
    C -- "Non" --> E["Essayer mouvement DROITE et BAS"]
    E --> F{"Mouvement valide ?"}
    F -- "Oui" --> G["Marquer case comme faisant partie du chemin"]
    G --> H["Appel récursif pour nouvelle position"]
    H -- "Succès" --> D
    H -- "Échec" --> I["Démousser la case - Backtrack"]
    I --> J{"Toutes directions essayées ?"}
    F -- "Non" --> J
    J -- "Non" --> E
    J -- "Oui" --> K["Retourner Échec"]`
  },
  {
    id: 'n-queens',
    name: 'Problème des N-Reines (N-Queens)',
    category: 'Backtracking',
    description: "Le défi consiste à placer N reines sur un échiquier de N×N de telle sorte qu'aucune reine ne puisse en attaquer une autre (ni sur la même ligne, ni sur la même colonne, ni sur les diagonales). L'algorithme place les reines colonne par colonne et vérifie la sécurité de chaque position. S'il devient impossible de placer une reine dans une colonne donnée, il revient à la colonne précédente pour déplacer la reine qui y a été placée, illustrant parfaitement la puissance du backtracking.",
    complexity: {
      time: 'O(N!)',
      space: 'O(N²)',
    },
    pseudoCode: `procedure solveNQueens(board, col)
  if col >= N return true
  for i from 0 to N-1
    if isSafe(board, i, col)
      board[i][col] = 1
      if solveNQueens(board, col + 1) return true
      board[i][col] = 0 // backtrack
  return false`,
    mermaid: `graph TD
    A["Début"] --> B["Placer Reine dans la colonne c = 0"]
    B --> C{"Toutes les reines placées ?"}
    C -- "Oui" --> D["Retourner Succès"]
    C -- "Non" --> E["Parcourir chaque ligne l de la colonne c"]
    E --> F{"Position [l,c] est-elle sûre ?"}
    F -- "Oui" --> G["Placer la reine à [l,c]"]
    G --> H["Appel récursif pour colonne c + 1"]
    H -- "Succès" --> D
    H -- "Échec" --> I["Retirer la reine - Backtrack"]
    I --> J{"Toutes les lignes essayées ?"}
    F -- "Non" --> J
    J -- "Non" --> E
    J -- "Oui" --> K["Retourner Échec"]`
  },
  {
    id: 'sudoku-solver',
    name: 'Résolveur de Sudoku (Sudoku Solver)',
    category: 'Backtracking',
    description: "Un algorithme qui résout n'importe quelle grille de Sudoku valide. Il recherche les cases vides et tente d'y placer un chiffre de 1 à 9 en vérifiant les contraintes de ligne, de colonne et de bloc 3×3. S'il ne parvient pas à compléter la grille avec un choix donné, il annule ce choix et en essaie un autre. Bien que le Sudoku soit un problème NP-complet, le backtracking permet de résoudre les grilles 9×9 standard de manière quasi instantanée.",
    complexity: {
      time: 'O(9^(N*N))',
      space: 'O(N²)',
    },
    pseudoCode: `procedure solveSudoku(grid)
  if no empty cell return true
  (row, col) = findEmptyCell(grid)
  for num from 1 to 9
    if isSafe(grid, row, col, num)
      grid[row][col] = num
      if solveSudoku(grid) return true
      grid[row][col] = 0 // backtrack
  return false`,
    mermaid: `graph TD
    A["Début"] --> B["Trouver une case vide [l,c]"]
    B --> C{"Plus de case vide ?"}
    C -- "Oui" --> D["Retourner Succès"]
    C -- "Non" --> E["Essayer chiffre n de 1 à 9"]
    E --> F{"Chiffre n est-il valide ?"}
    F -- "Oui" --> G["Placer n dans la case [l,c]"]
    G --> H["Appel récursif pour case suivante"]
    H -- "Succès" --> D
    H -- "Échec" --> I["Vider la case - Backtrack"]
    I --> J{"Tous chiffres essayés ?"}
    F -- "Non" --> J
    J -- "Non" --> E
    J -- "Oui" --> K["Retourner Échec"]`
  },
];
