import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Jan01 {
    // ! ============= LC695. Max Area of Island ============
    // ! ============= LC1034. Coloring A Border ============
    // ! ============= LC1020. Number of Enclaves ============

    // ! ============= LC542. 01 Matrix ============
    public static int dfsHelper(int[][] mat, int row, int col, boolean[][] visited) {
        return -1;
    }

    public static int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        boolean[][] visited = new boolean[m][n];

        int[][] res = new int[m][n];
        return res;
    }

    // ! ============= GFG. Undirected Graph Cycle DFS ============
    public static boolean hasCycleDFS(ArrayList<ArrayList<Integer>> adj, int src, int prev, boolean[] visited) {
        if (visited[src])
            return true;

        visited[src] = true;
        for (int curr : adj.get(src)) {
            if (curr != prev)
                if (hasCycleDFS(adj, curr, src, visited))
                    return true;
        }
        return false;
    }

    // @ TC --> O(N + V+E)
    // @ SC --> O(N) + O(V) --> Stack Space
    public static boolean isCycle2(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i])
                if (hasCycleDFS(adj, i, -1, visited))
                    return true;
        }
        return false;
    }

    // ! ============= GFG. Undirected Graph Cycle BFS ============
    public static boolean hasCycleBFS(ArrayList<ArrayList<Integer>> adj, int src, boolean[] visited) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[] { src, -1 });
        visited[0] = true;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int u = curr[0];
            int prev = curr[1];

            for (int v : adj.get(u)) {
                if (v != prev) {
                    if (visited[v])
                        return true;
                    else {
                        visited[v] = true;
                        q.offer(new int[] { v, u });
                    }
                }
            }

        }
        return false;
    }

    // @ TC --> O( V + E)
    // @ SC --> O( V )
    public static boolean isCycle1(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i])
                if (hasCycleBFS(adj, i, visited))
                    return true;
        }
        return false;
    }

    // ! ============= LC994. Rotting Oranges ============
    public static boolean isValidOrange(int[][] grid, int row, int col) {
        if (row < 0 || row > grid.length - 1 || col < 0 || col > grid[0].length - 1)
            return false;
        return grid[row][col] == 1;
    }

    // @ TC --> O(M*N + M*N*4)
    // @ SC --> (M*N)
    public static int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        int[] visited[] = new int[m][n];
        int fresh = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    visited[i][j] = 2;
                    q.offer(new int[] { i, j, 0 });
                } else if (grid[i][j] == 1)
                    fresh++;
            }
        }
        if (fresh == 0)
            return 0;

        int time = 0;

        int[] xA = { -1, 0, +1, 0 };
        int[] yA = { 0, +1, 0, -1 };

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            time = Math.max(curr[2], time);
            for (int j = 0; j < 4; j++) {
                int row = curr[0] + xA[j];
                int col = curr[1] + yA[j];
                if (isValidOrange(grid, row, col) && visited[row][col] != 2) {
                    visited[row][col] = 2;
                    fresh--;
                    q.offer(new int[] { row, col, curr[2] + 1 });
                }
            }
        }

        if (fresh > 0)
            return -1;

        return time;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC994. Rotting Oranges ✅
// 2. GFG. Undirected Graph Cycle BFS ✅
// 3. GFG. Undirected Graph Cycle DFS ✅