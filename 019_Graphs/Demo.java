public class Demo {
    public static void main(String[] args) {
        // UnDirectedUnWeightedMatrix udg = new UnDirectedUnWeightedMatrix(5);
        // int[][] UndirectedEdges = {
        //         { 0, 1 },
        //         { 0, 4 },
        //         { 1, 4 },
        //         { 1, 2 },
        //         { 2, 4 },
        //         { 2, 3 },
        //         { 3, 4 },
        // };

        // for (int[] edge : UndirectedEdges)
        //     udg.addEdge(edge[0], edge[1]);

        // udg.DFSIterative(1);
        // udg.DFSRecursive(1);

        DirectedUnWeightedMatrix dug = new DirectedUnWeightedMatrix(5);
        int[][] directedEdges = {
                { 0, 1 },
                { 0, 4 },
                { 1, 2 },
                { 1, 4 },
                { 4, 2 },
                { 4, 3 },
                { 3, 2 },
        };

        for (int[] edge : directedEdges)
            dug.addEdge(edge[0], edge[1]);

        dug.BFS(1);
    }
}