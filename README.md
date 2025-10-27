
Core Ideas

Each cell’s value is the earliest time it becomes enterable.

Along any path, the time you arrive is the max of all cell values on that path.

Therefore, we want a path that minimizes the maximum cell value encountered → classic for Dijkstra.


Approach 1: Dijkstra (Priority Queue) — Recommended

Treat each cell as a node. Distance of a node = min possible max height to reach it.

Start at (0,0) with cost = grid[0][0].

Pop the cell with the smallest “cost” from a min-heap.

Relax neighbors with newCost = max(currentCost, grid[nx][ny]).

First time we pop (n-1,n-1), that cost is the answer.


Time: O(n^2 log n) (each of n^2 cells enters PQ; heap ops log n^2).
Space: O(n^2).Approach 2: Binary Search on Time + BFS/DFS

Binary search t over [max(grid[0][0], 0) .. n*n-1].
For a candidate t, run BFS/DFS only through cells <= t.

If (n-1,n-1) is reachable → try smaller t.

Else → increase t.


Time: ~ O(n^2 log (n^2)) = O(n^2 log n) with a small constant.
Space: O(n^2).# Graph-Dijkstra-Min-time-to-reach-end-using-priority-queue-grid-pathfinding-
