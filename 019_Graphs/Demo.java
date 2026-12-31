import java.util.ArrayList;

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

        // udg.display();

        // udg.DFSIterative(1);
        // udg.DFSRecursive(1);

        // DirectedUnWeightedMatrix dug = new DirectedUnWeightedMatrix(5);
        // int[][] directedEdges = {
        //         { 0, 1 },
        //         { 0, 4 },
        //         { 1, 2 },
        //         { 1, 4 },
        //         { 4, 2 },
        //         { 4, 3 },
        //         { 3, 2 },
        // };

        // for (int[] edge : directedEdges)
        //     dug.addEdge(edge[0], edge[1]);

        // dug.BFS(1);

        // Test.test(5);

        // int[][] unDirectedEdges = {
        //         { 0, 1 },
        //         { 0, 4 },
        //         { 1, 4 },
        //         { 1, 2 },
        //         { 2, 4 },
        //         { 2, 3 },
        //         { 3, 4 },
        // };

        // UndirectedUnWeightedList udl = new UndirectedUnWeightedList(5);

        // for (int[] edge : unDirectedEdges)
        //     udl.addEdge(edge[0], edge[1]);

        // udl.display();

        int[][] edges = new int[][] {
                new int[] { 2, 3, 1 },
                new int[] { 0 },
                new int[] { 0, 4 },
                new int[] { 0 },
                new int[] { 2 }
        };
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int[] edge : edges) {
            ArrayList<Integer> lis = new ArrayList<>();
            for (int i : edge)
                lis.add(i);
            adj.add(lis);
        }

        // System.out.println(Dec30.dfs(adj));

        int[][] mat = {
                { 1, 0, 0 },
                { 0, 1, 0 },
                { 0, 0, 1 }
        };

        System.out.println(Dec30.findCircleNum(mat));
    }
}
