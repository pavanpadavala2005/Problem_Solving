import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Dec31 {
    // ! ============= LC695. Max Area of Island ============
    // ! ============= LC1034. Coloring A Border ============

    // ! ============= LC ============

    // ! ============= LC463. Island Perimeter ============
    public static int islandPerimeterBetter(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int res = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    res += 4;
                    if (isLand(grid, i - 1, j))
                        res--;
                    if (isLand(grid, i, j + 1))
                        res--;
                    if (isLand(grid, i + 1, j))
                        res--;
                    if (isLand(grid, i, j - 1))
                        res--;
                }
            }
        }
        return res;
    }

    private static boolean isLand(int[][] grid, int row, int col) {
        if (row < 0 || row > grid.length - 1 || col < 0 || col > grid[0].length - 1)
            return false;
        return grid[row][col] == 1;
    }

    private static int perimeterBfs(int[][] grid, int i, int j, int m, int n) {
        boolean[][] visited = new boolean[m][n];
        int res = 0;
        Queue<int[]> q = new LinkedList<>();
        visited[i][j] = true;
        q.offer(new int[] { i, j });

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            res += 4;
            int[] xA = { -1, 0, +1, 0 };
            int[] yA = { 0, +1, 0, -1 };
            for (int k = 0; k < 4; k++) {
                int row = curr[0] + xA[k];
                int col = curr[1] + yA[k];
                if (isLand(grid, row, col)) {
                    res -= 1;
                    if (!visited[row][col]) {
                        visited[row][col] = true;
                        q.offer(new int[] { row, col });
                    }
                }
            }
        }
        return res;
    }

    public static int islandPerimeterBrute(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int row = 0;
        int col = 0;
        boolean found = false;
        while (row < m) {
            col = 0;
            while (col < n) {
                if (grid[row][col] == 1) {
                    found = true;
                    break;
                }
                col++;
            }
            if (found)
                break;
            row++;
        }
        return perimeterBfs(grid, row, col, m, n);
    }

    // ! ============= LC733. Flood Fill ============
    private static void floodFillDfs(int[][] mat, int i, int j, int curr, int color, boolean[][] visited) {
        if (i < 0 || i > mat.length - 1 || j < 0 || j > mat[0].length - 1)
            return;

        if (mat[i][j] == color)
            return;

        if (visited[i][j] || mat[i][j] != curr)
            return;

        visited[i][j] = true;
        mat[i][j] = color;

        floodFillDfs(mat, i - 1, j, curr, color, visited);
        floodFillDfs(mat, i, j + 1, curr, color, visited);
        floodFillDfs(mat, i + 1, j, curr, color, visited);
        floodFillDfs(mat, i, j - 1, curr, color, visited);
    }

    // @ TC --> O(M*N + V)
    // @ SC --> O(M*N)
    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;

        int[][] mat = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                mat[i][j] = image[i][j];

        boolean[][] visited = new boolean[m][n];
        floodFillDfs(mat, sr, sc, mat[sr][sc], color, visited);
        return mat;
    }

    // ! ============= GFG. Count Islands ============
    private static void dfs(ArrayList<String> grid, int m, int n, int i, int j, boolean[][] visited) {
        if (i < 0 || i > m - 1 || j < 0 || j > n - 1)
            return;

        if (grid.get(i).charAt(j) == 'W' || visited[i][j])
            return;

        visited[i][j] = true;

        int[] xA = { -1, -1, -1, 0, +1, +1, +1, 0 };
        int[] yA = { -1, 0, +1, +1, +1, 0, -1, -1 };

        for (int k = 0; k < 8; k++)
            dfs(grid, m, n, i + xA[k], j + yA[k], visited);
    }

    // @ TC --> O(M*N + V)
    // @ SC --> O(M*N)
    public static int countIslandsBetter(ArrayList<String> grid) {
        int m = grid.size();
        int n = grid.get(0).length();

        boolean[][] visited = new boolean[m][n];

        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid.get(i).charAt(j) == 'L' && !visited[i][j]) {
                    dfs(grid, m, n, i, j, visited);
                    count++;
                }
            }
        }
        return count;
    }

    // ! ============= LC200. Number of Islands ============
    public static boolean isValid(int m, int n, int i, int j) {
        return i >= 0 && i <= m - 1 && j >= 0 && j <= n - 1;
    }

    public static void numIslandsBfs(char[][] grid, int m, int n, int i, int j, boolean[][] visited) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[] { i, j });
        visited[i][j] = true;

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            // int[] xA = { -1, -1, -1, 0, +1, +1, +1, 0 };
            // int[] yA = { -1, 0, +1, +1, +1, 0, -1, -1 };
            int[] xA = { -1, 0, +1, 0 };
            int[] yA = { 0, +1, 0, -1 };

            for (int k = 0; k < 4; k++) {
                int row = curr[0] + xA[k];
                int col = curr[1] + yA[k];
                if (isValid(m, n, row, col) && grid[row][col] == '1' && !visited[row][col]) {
                    visited[row][col] = true;
                    q.offer(new int[] { row, col });
                }
            }
        }
    }

    // @ TC --> O(V)
    // @ SC --> O(V)
    public static void numIslandsDfs(char[][] grid, int m, int n, int i, int j, boolean[][] visited) {
        if (i < 0 || i > m - 1 || j < 0 || j > n - 1)
            return;

        if (grid[i][j] == '0' || visited[i][j])
            return;

        visited[i][j] = true;

        numIslandsDfs(grid, m, n, i - 1, j + 0, visited);
        numIslandsDfs(grid, m, n, i + 0, j + 1, visited);
        numIslandsDfs(grid, m, n, i + 1, j + 0, visited);
        numIslandsDfs(grid, m, n, i + 0, j - 1, visited);
    }

    // @ TC --> O(N*M + V)
    // @ SC --> O(M*N)
    public static int numIslandsBetter(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    count++;
                    numIslandsDfs(grid, m, n, i, j, visited);
                }
            }
        }
        return count;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC200. Number of Islands ✅
// 2. GFG. Count Islands ✅
// 3. LC733. Flood Fill ✅
// 4. LC463. Island Perimeter ✅
