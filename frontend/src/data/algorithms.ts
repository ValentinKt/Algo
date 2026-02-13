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
}

export const ALGORITHMS: Algorithm[] = [
  // Sorting
  {
    id: 'bubble-sort',
    name: 'Bubble Sort',
    category: 'Sorting',
    description: 'A simple sorting algorithm that repeatedly steps through the list, compares adjacent elements and swaps them if they are in the wrong order.',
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
  },
  {
    id: 'counting-sort',
    name: 'Counting Sort',
    category: 'Sorting',
    description: 'A non-comparison based sorting algorithm that counts the occurrences of each unique element in the array.',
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
  },
  {
    id: 'heap-sort',
    name: 'Heap Sort',
    category: 'Sorting',
    description: 'A comparison-based sorting technique based on Binary Heap data structure. It is similar to selection sort where we first find the maximum element and place the maximum element at the end.',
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
  },
  {
    id: 'insertion-sort',
    name: 'Insertion Sort',
    category: 'Sorting',
    description: 'A simple sorting algorithm that builds the final sorted array one item at a time. It is much less efficient on large lists than more advanced algorithms.',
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
  },
  {
    id: 'merge-sort',
    name: 'Merge Sort',
    category: 'Sorting',
    description: 'A divide and conquer algorithm that was invented by John von Neumann in 1945. It divides the input array into two halves, calls itself for the two halves, and then merges the two sorted halves.',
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
  },
  {
    id: 'quick-sort',
    name: 'Quick Sort',
    category: 'Sorting',
    description: 'An efficient sorting algorithm, serving as a systematic method for placing the elements of an array in order. It is a divide and conquer algorithm.',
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
  },
  {
    id: 'radix-sort',
    name: 'Radix Sort',
    category: 'Sorting',
    description: 'A non-comparative sorting algorithm that sorts data with integer keys by grouping keys by the individual digits which share the same significant position and value.',
    complexity: {
      time: 'O(d * (n + b))',
      space: 'O(n + b)',
    },
    pseudoCode: `procedure radixSort(array)
  max = findMax(array)
  for exp = 1, 10, 100... while max/exp > 0
    countingSortByDigit(array, exp)
end procedure`,
  },
  {
    id: 'selection-sort',
    name: 'Selection Sort',
    category: 'Sorting',
    description: 'A simple comparison-based sorting algorithm. It divides the input list into two parts: a sorted sublist of items which is built up from left to right at the front of the list, and a sublist of the remaining unsorted items.',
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
  },
  {
    id: 'shell-sort',
    name: 'Shell Sort',
    category: 'Sorting',
    description: 'A generalization of insertion sort that allows the exchange of items that are far apart. The idea is to arrange the list of elements so that, starting anywhere, taking every h-th element produces a sorted list.',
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
  },

  // Searching
  {
    id: 'binary-search',
    name: 'Binary Search',
    category: 'Searching',
    description: 'A fast search algorithm with run-time complexity of O(log n). This search algorithm works on the principle of divide and conquer.',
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
  },
  {
    id: 'jump-search',
    name: 'Jump Search',
    category: 'Searching',
    description: 'An algorithm for searching in a sorted array. It checks fewer elements than linear search by jumping ahead by fixed steps.',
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
  },
  {
    id: 'linear-search',
    name: 'Linear Search',
    category: 'Searching',
    description: 'The simplest search algorithm that checks every element in the list sequentially until a match is found or the whole list has been searched.',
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
  },

  // Backtracking
  {
    id: 'graph-coloring',
    name: 'Graph Coloring',
    category: 'Backtracking',
    description: 'A way of coloring the vertices of a graph such that no two adjacent vertices share the same color, using at most M colors.',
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
  },
  {
    id: 'knights-tour',
    name: "Knight's Tour",
    category: 'Backtracking',
    description: "A sequence of moves of a knight on a chessboard such that the knight visits every square exactly once.",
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
  },
  {
    id: 'rat-in-a-maze',
    name: 'Rat in a Maze',
    category: 'Backtracking',
    description: 'Finding a path from source to destination in a maze with some blocked cells.',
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
  },
  {
    id: 'n-queens',
    name: 'N-Queens',
    category: 'Backtracking',
    description: 'The problem of placing N chess queens on an N×N chessboard so that no two queens threaten each other.',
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
  },
  {
    id: 'sudoku-solver',
    name: 'Sudoku Solver',
    category: 'Backtracking',
    description: 'A logic-based, combinatorial number-placement puzzle. The objective is to fill a 9×9 grid with digits so that each column, each row, and each of the nine 3×3 subgrids contain all of the digits from 1 to 9.',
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
  },
];
