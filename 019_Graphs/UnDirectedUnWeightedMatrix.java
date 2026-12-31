// Using Matrix of Fixed size Vertices

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

public class UnDirectedUnWeightedMatrix {
    int v;
    int[][] mat;

    public UnDirectedUnWeightedMatrix(int v) {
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
        this.mat[u][v] = 0;
        this.mat[v][u] = 0;
    }

    public boolean hasEdge(int u, int v) {
        if (!validVertex(u) || !validVertex(v))
            return false;
        return this.mat[u][v] == 1;
    }

    public List<Integer> getNeighbors(int vertex) {
        List<Integer> res = new ArrayList<>();
        if (!validVertex(vertex))
            return res;
        for (int i = 0; i < this.v; i++)
            if (this.mat[vertex][i] == 1)
                res.add(i);
        return res;
    }

    public void BFS(int vertex) {
        if (!validVertex(vertex))
            return;

        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[this.v];

        q.offer(vertex);
        visited[vertex] = true;

        while (!q.isEmpty()) {
            int curr = q.poll();
            System.out.print(curr + " ");
            for (int i = 0; i < this.v; i++) {
                if (this.mat[curr][i] == 1 && !visited[i]) {
                    q.offer(i);
                    visited[i] = true;
                }
            }
        }
        System.out.println();
    }

    public void DFSIterative(int vertex) {
        if (!validVertex(vertex))
            return;
        Stack<Integer> st = new Stack<>();
        boolean[] visited = new boolean[this.v];
        st.push(vertex);
        visited[vertex] = true;
        while (!st.isEmpty()) {
            int curr = st.pop();
            System.out.print(curr + " ");
            for (int i = 0; i < this.v; i++) {
                if (this.mat[curr][i] == 1 && !visited[i]) {
                    st.push(i);
                    visited[i] = true;
                }
            }
        }
        System.out.println();
    }

    public void DFSRecursive(int vertex) {
        if (!validVertex(vertex))
            return;
        boolean[] visited = new boolean[this.v];
        DFSHelper(vertex, visited);
        System.out.println();
    }

    private void DFSHelper(int curr, boolean[] visited) {
        System.out.print(curr + " ");
        visited[curr] = true;

        for (int i = 0; i < this.v; i++) {
            if (this.mat[curr][i] == 1 && !visited[i]) {
                visited[i] = true;
                DFSHelper(i, visited);
            }
        }
    }

    public void display() {
        System.out.print("  ");
        for (int i = 0; i < this.v; i++)
            System.out.print((char) ('A' + i) + " ");
        System.out.println();

        for (int i = 0; i < this.v; i++) {
            System.out.print((char) ('A' + i) + " ");
            for (int j = 0; j < this.v; j++) {
                System.out.print(this.mat[i][j] + " ");
            }
            System.out.println();
        }
    }
}