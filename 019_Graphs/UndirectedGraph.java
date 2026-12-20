import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class UndirectedGraph {
    int v;
    int[][] mat;

    public UndirectedGraph(int v) {
        this.v = v;
        this.mat = new int[v][v];
    }

    private boolean validVertex(int vertex) {
        return vertex >= 0 && vertex < this.v;
    }

    public void addEdge(int u, int v) {
        if (!validVertex(u) || !validVertex(v))
            return;
        this.mat[u][v] = 1;
        this.mat[v][u] = 1;
    }

    public void removeEdge(int u, int v) {
        if (!validVertex(u) || !validVertex(v))
            return;
        this.mat[u][v] = 1;
        this.mat[v][u] = 1;
    }

    public boolean hasEdge(int u, int v) {
        if (!validVertex(u) || !validVertex(v))
            return false;
        return this.mat[u][v] == 1;
    }

    public List<Integer> getNeighbours(int vertex) {
        List<Integer> res = new ArrayList<>();
        if (!validVertex(vertex))
            return res;

        for (int i = 0; i < this.v; i++)
            if (this.mat[vertex][i] == 1)
                res.add(i);
        return res;
    }

    public void BFS(int start) {
        if (!validVertex(start))
            return;
        boolean[] visited = new boolean[this.v];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.offer(start);
        while (!q.isEmpty()) {
            int curr = q.poll();
            System.out.println(curr + " ");
            for (int i = 0; i < this.v; i++) {
                if (this.mat[curr][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    q.offer(i);
                }
            }
        }
    }

    public void DFS(int start) {
        if (!validVertex(start))
            return;
        boolean[] visited = new boolean[this.v];
        dfsHelper(start, visited);
    }

    private void dfsHelper(int curr, boolean[] visited) {
        visited[curr] = true;
        System.out.println(curr + " ");
        for (int i = 0; i < this.v; i++) {
            if (this.mat[curr][i] == 1 && !visited[i]) {
                dfsHelper(i, visited);
            }
        }
    }
}