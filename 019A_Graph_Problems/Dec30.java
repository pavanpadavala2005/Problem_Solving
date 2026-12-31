import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Dec30 {
    // ! ============= GFG. BFS of Graph ============
    // @ TC --> O(V + E)
    // @ SC --> O(V)
    public static ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        ArrayList<Integer> res = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        q.offer(0);
        visited[0] = true;

        while (!q.isEmpty()) {
            int u = q.poll();
            res.add(u);
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    q.offer(v);
                }
            }
        }
        return res;
    }

    // ! ============= GFG. DFS of Graph ============
    // @ TC --> O(V + E)
    // @ SC --> O(V) --> Recursive Stack Space so Ignorable
    public static void dfsHelper(ArrayList<ArrayList<Integer>> adj, int u, ArrayList<Integer> res, boolean[] visited) {
        visited[u] = true;
        res.add(u);
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                visited[v] = true;
                dfsHelper(adj, v, res, visited);
            }
        }
    }

    public static ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> res = new ArrayList<>();
        int n = adj.size();
        boolean[] visited = new boolean[n];
        dfsHelper(adj, 0, res, visited);
        return res;
    }

    // ! ============= LC547. Number of Provinces ============
    // @ TC --> O(V + E)
    // @ SC --> O(V)
    public static void bfsHelper(int[][] mat, int curr, boolean[] visited) {
        visited[curr] = true;
        Queue<Integer> q = new LinkedList<>();
        q.offer(curr);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v = 0; v < mat.length; v++) {
                if (mat[u][v] == 1 && !visited[v]) {
                    visited[v] = true;
                    q.offer(v);
                }
            }
        }
    }

    // @ TC --> O(V + V + E)
    // @ SC --> O(V + V)
    public static int findCircleNum(int[][] mat) {
        int n = mat.length;
        int count = 0;
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                bfsHelper(mat, i, visited);
            }
        }
        return count;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. GFG. BFS of Graph ✅
// 2. GFG. DFS of Graph ✅
// 3. LC547. Number of Provinces ✅
