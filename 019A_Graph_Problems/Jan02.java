import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Jan02 {
    // ! ============= LC695. Max Area of Island ============
    // ! ============= LC1034. Coloring A Border ============
    // ! ============= LC785. Is Graph Bipartite? ============

    // ! ============= LC1020. Number of Enclaves ============
    // @ TC --> O(V+E)
    // @ SC --> O(V+E) --> recursive Stack Space
    private static int numEnclavesDFS(int[][] grid, int i, int j, boolean[][] visited) {
        if (i < 0 || i > grid.length - 1 || j < 0 || j > grid[0].length - 1)
            return 0;

        if (grid[i][j] == 0 || visited[i][j])
            return 0;

        visited[i][j] = true;

        return 1 + numEnclavesDFS(grid, i - 1, j, visited) +
                numEnclavesDFS(grid, i, j + 1, visited) +
                numEnclavesDFS(grid, i + 1, j, visited) +
                numEnclavesDFS(grid, i, j - 1, visited);

    }

    // @ TC --> O( M + N + M*N + (V+E))
    // @ SC --> O( M *N )
    public static int numEnclaves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        for (int i = 0; i < n; i++) {
            if (grid[0][i] == 1)
                numEnclavesDFS(grid, 0, i, visited);
            if (grid[m - 1][i] == 1)
                numEnclavesDFS(grid, m - 1, i, visited);
        }
        for (int j = 1; j < m - 1; j++) {
            if (grid[j][0] == 1)
                numEnclavesDFS(grid, j, 0, visited);
            if (grid[j][n - 1] == 1)
                numEnclavesDFS(grid, j, n - 1, visited);
        }

        int count = 0;
        for (int i = 1; i < m - 1; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    count += numEnclavesDFS(grid, i, j, visited);
                    // count++;
                }
            }
        }
        return count;
    }

    // ! ============= LC130. Surrounded Regions ============
    public static void dfsHelper(char[][] board, int i, int j, boolean[][] visited) {
        if (i < 0 || i > board.length - 1 || j < 0 || j > board[0].length - 1)
            return;

        if (board[i][j] == 'X' || visited[i][j])
            return;

        visited[i][j] = true;
        dfsHelper(board, i - 1, j, visited);
        dfsHelper(board, i, j + 1, visited);
        dfsHelper(board, i + 1, j, visited);
        dfsHelper(board, i, j - 1, visited);
    }

    // ! Using Boundary Technique
    // @ TC --> O(M + N + M*N)
    // @ SC --> O(M*N)
    public static void solveOptimal(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < n; i++) {
            if (board[0][i] == 'O')
                dfsHelper(board, 0, i, visited);
            if (board[m - 1][i] == 'O')
                dfsHelper(board, m - 1, i, visited);
        }

        for (int j = 1; j < m - 1; j++) {
            if (board[j][0] == 'O')
                dfsHelper(board, j, 0, visited);
            if (board[j][n - 1] == 'O')
                dfsHelper(board, j, n - 1, visited);
        }

        for (int i = 1; i < m - 1; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (board[i][j] == 'O' && !visited[i][j])
                    board[i][j] = 'X';
            }
        }
    }

    // ! Using Spiral Technique 
    // @ TC --> O(M + N + M*N)
    // @ SC --> O(M*N)
    public static void solveBrute(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        int top = 0;
        int left = 0;
        int right = n - 1;
        int bottom = m - 1;
        int t = 1;
        while (t > 0) {
            for (int i = left; i <= right; i++) {
                if (board[top][i] == 'O')
                    dfsHelper(board, top, i, visited);

            }
            top++;
            for (int j = top; j <= bottom; j++) {
                if (board[j][right] == 'O')
                    dfsHelper(board, j, right, visited);

            }

            right--;
            if (top <= bottom) {
                for (int k = right; k >= left; k--)
                    if (board[bottom][k] == 'O')
                        dfsHelper(board, bottom, k, visited);
                bottom--;
            }

            if (left <= right) {
                for (int l = bottom; l >= top; l--)
                    if (board[l][left] == 'O')
                        dfsHelper(board, l, left, visited);
                left++;
            }
            t--;
        }

        for (int i = 1; i < m - 1; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (board[i][j] == 'O' && !visited[i][j])
                    board[i][j] = 'X';
            }
        }
    }

    // ! ============= LC542. 01 Matrix ============
    // @ TC --> O(M*N + M*N)
    // @ SC --> O(M*N)
    public static int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int[][] res = new int[m][n];
        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0)
                    q.offer(new int[] { i, j });
                else
                    res[i][j] = -1;
            }
        }

        int[] xA = { -1, 0, +1, 0 };
        int[] yA = { 0, +1, 0, -1 };
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int x = curr[0];
            int y = curr[1];
            for (int i = 0; i < 4; i++) {
                int newX = x + xA[i];
                int newY = y + yA[i];
                if (isValid(m, n, newX, newY) && res[newX][newY] == -1) {
                    res[newX][newY] = res[x][y] + 1;
                    q.offer(new int[] { newX, newY });
                }
            }
        }

        return res;
    }

    // ! ============= GFG. Distance of Nearest 1 in Grid ============
    private static boolean isValid(int m, int n, int row, int col) {
        if (row < 0 || row > m - 1 || col < 0 || col > n - 1)
            return false;
        return true;
    }

    // ! With Visited Matrix 
    // @ TC --> O(M*N + M*N + M*N) 
    // @ SC --> O(M*N + M*N + M*N) --> Visited + Mat + Queue
    public static ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        int[][] mat = new int[m][n];

        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    q.offer(new int[] { i, j, 0 });
                    visited[i][j] = true;
                }
            }
        }

        int[] xA = { -1, 0, +1, 0 };
        int[] yA = { 0, +1, 0, -1 };
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int x = curr[0];
            int y = curr[1];
            int dist = curr[2];
            mat[x][y] = dist;

            for (int i = 0; i < 4; i++) {
                int newX = x + xA[i];
                int newY = y + yA[i];
                if (isValid(m, n, newX, newY) && grid[newX][newY] == 0 && !visited[newX][newY]) {
                    q.offer(new int[] { newX, newY, dist + 1 });
                    visited[newX][newY] = true;
                }
            }
        }

        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            ArrayList<Integer> lis = new ArrayList<>();
            for (int j = 0; j < n; j++)
                lis.add(mat[i][j]);
            res.add(lis);
        }

        return res;
    }

    // ! Without Visited Matrix
    // @ TC --> O(M*N + M*N + M*N)
    // @ SC --> O(M*N + M*N)
    public static ArrayList<ArrayList<Integer>> nearestOptimal(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] mat = new int[m][n];

        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1)
                    q.offer(new int[] { i, j });
                else
                    mat[i][j] = -1;
            }
        }

        int[] xA = { -1, 0, +1, 0 };
        int[] yA = { 0, +1, 0, -1 };

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int x = curr[0];
            int y = curr[1];

            for (int i = 0; i < 4; i++) {
                int newX = x + xA[i];
                int newY = y + yA[i];
                if (isValid(m, n, newX, newY) && mat[newX][newY] == -1) {
                    mat[newX][newY] = mat[x][y] + 1;
                    q.offer(new int[] { newX, newY });
                }
            }
        }

        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            ArrayList<Integer> lis = new ArrayList<>();
            for (int j = 0; j < n; j++)
                lis.add(mat[i][j]);
            res.add(lis);
        }

        return res;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. GFG. Distance of Nearest 1 in Grid ✅
// 2. LC542. 01 Matrix ✅
// 3. LC130. Surrounded Regions ✅
// 4. LC1020. Number of Enclaves ✅