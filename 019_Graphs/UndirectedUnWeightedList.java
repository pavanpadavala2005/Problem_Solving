import java.util.ArrayList;

public class UndirectedUnWeightedList {
    int v;
    ArrayList<Integer>[] list;

    public UndirectedUnWeightedList(int v) {
        this.v = v;
        this.list = new ArrayList[v];

        for (int i = 0; i < this.v; i++)
            this.list[i] = new ArrayList<>();
    }

    public boolean validVertex(int vertex) {
        return vertex >= 0 && vertex < this.v;
    }

    public void addEdge(int u, int v) {
        if (!validVertex(v) || !validVertex(u))
            return;
        this.list[u].add(v);
        this.list[v].add(u);
    }

    public void removeEdge(int u, int v) {
        if (!validVertex(v) || !validVertex(u))
            return;
        this.list[u].remove(Integer.valueOf(v));
        this.list[v].remove(Integer.valueOf(u));
    }

    public boolean hasEdge(int u, int v) {
        if (!validVertex(v) || !validVertex(u))
            return false;
        return this.list[u].contains(v);
    }

    public ArrayList<Integer> getNeighbors(int vertex) {
        if (!validVertex(vertex))
            return new ArrayList<>();
        return this.list[vertex];
    }

    public int getDegree(int vertex) {
        if (!validVertex(vertex))
            return 0;
        return this.list[vertex].size();
    }

    public void display() {
        for (int i = 0; i < this.v; i++) {
            System.out.println(i + "->" + this.list[i]);
        }
    }

}