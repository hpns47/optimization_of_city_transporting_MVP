# Assignment 3: Minimum Spanning Tree Algorithms

## Overview
This project implements two algorithms for finding the Minimum Spanning Tree (MST) of a graph: **Prim’s Algorithm** and **Kruskal’s Algorithm**. The implementation includes performance analysis and comparison of the two algorithms on various graph datasets.

## Algorithms Description

### Prim’s Algorithm
Prim’s algorithm is a greedy algorithm that builds the MST by starting with a single vertex and repeatedly adding the smallest edge that connects a vertex in the MST to a vertex outside the MST. It uses a priority queue to efficiently select the next edge. This algorithm is particularly efficient for dense graphs.

**Key Features:**
- Time Complexity: O(E + V log V) using a priority queue.
- Suitable for adjacency list representation.
- Efficient for dense graphs.

### Kruskal’s Algorithm
Kruskal’s algorithm is another greedy algorithm that builds the MST by sorting all edges in non-decreasing order of weight and adding edges one by one, ensuring no cycles are formed. It uses a Disjoint Set Union (DSU) structure to manage connected components.

**Key Features:**
- Time Complexity: O(E log E) due to edge sorting.
- Works directly with edge lists.
- Suitable for sparse graphs.

## Analytical Report

### 1. Summary of Input Data and Algorithm Results
Three graphs were analyzed, with the following IDs and characteristics:

- **Graph ID 3**: 6 vertices, 9 edges  
- **Graph ID 4**: 11 vertices, 14 edges  
- **Graph ID 5**: 24 vertices, 29 edges  

For each graph, two algorithms were applied: **Prim’s** and **Kruskal’s** Minimum Spanning Tree (MST) algorithms. The results include the total cost of the MST, execution time (in milliseconds), and the count of key operations performed.

| Graph ID | Algorithm | Total Cost | Execution Time (ms) | Operations Count |
|----------|-----------|------------|---------------------|------------------|
| 3        | Prim      | 13         | 1.142               | 52               |
| 3        | Kruskal   | 13         | 1.508               | 52               |
| 4        | Prim      | 37         | 0.045               | 99               |
| 4        | Kruskal   | 37         | 0.054               | 123              |
| 5        | Prim      | 105        | 0.034               | 199              |
| 5        | Kruskal   | 105        | 0.127               | 280              |

### 2. Comparison: Prim’s vs Kruskal’s Algorithms

- **Efficiency**: Both algorithms produce the same MST cost for each graph, confirming correctness.  
- **Performance**:  
  - Prim’s algorithm generally performs fewer operations and executes faster, especially on denser graphs.
  - Kruskal’s algorithm requires sorting all edges, which increases operation count and execution time as the number of edges grows.
- **Implementation**:  
  - Prim’s algorithm uses a priority queue to select the next edge, making it efficient for dense graphs.
  - Kruskal’s algorithm uses a disjoint-set (DSU) structure to avoid cycles, and is more straightforward for sparse graphs.

### 3. Conclusions

- **Graph Density**:  
  - Prim’s algorithm is preferable for dense graphs due to its adjacency-based edge selection.
  - Kruskal’s algorithm is more suitable for sparse graphs, where edge sorting is less costly.
- **Edge Representation**:  
  - Prim’s algorithm benefits from adjacency lists, while Kruskal’s works directly with edge lists.
- **Implementation Complexity**:  
  - Both algorithms are implemented in a modular and readable way, with explicit operation counters for analysis.
  - Prim’s requires a priority queue, Kruskal’s requires a DSU structure.
- **Assignment Outcome**:  
  - Implemented both algorithms from scratch.
  - Compared their performance on multiple graphs.
  - Provided detailed statistics for each run.

### 4. References

- No external sources were used(except AI for inputs)

---

**Note:**  
Graph IDs (3, 4, 5) correspond to different test cases with increasing size and complexity. The use of two algorithms allows for a direct comparison of their efficiency and suitability for different types of graphs. The assignment demonstrates practical implementation, analysis, and comparison of MST algorithms.
