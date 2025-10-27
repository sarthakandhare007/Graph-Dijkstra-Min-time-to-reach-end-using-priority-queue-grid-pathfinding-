import java.util.*;

class Solution {
    private static final int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};
    
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] vis = new boolean[n][n];
        // pq entries: int[]{costToReach, r, c}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{grid[0][0], 0, 0});
        
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cost = cur[0], r = cur[1], c = cur[2];
            if (vis[r][c]) continue;
            vis[r][c] = true;
            if (r == n - 1 && c == n - 1) return cost; // first pop = optimal
            
            for (int[] d : DIRS) {
                int nr = r + d[0], nc = c + d[1];
                if (nr < 0 || nc < 0 || nr >= n || nc >= n || vis[nr][nc]) continue;
                int nextCost = Math.max(cost, grid[nr][nc]);
                pq.offer(new int[]{nextCost, nr, nc});
            }
        }
        return -1; // unreachable (shouldn't happen for valid input)
    }
}
