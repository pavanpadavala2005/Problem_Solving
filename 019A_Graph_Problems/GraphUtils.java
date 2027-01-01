
import java.util.ArrayList;

public class GraphUtils {
    public static ArrayList<ArrayList<Integer>> getAdjList(int[][] mat) {
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for (int[] i : mat) {
            ArrayList<Integer> node = new ArrayList<>();
            for (int j : i)
                node.add(j);
            adjList.add(node);
        }
        return adjList;
    }
}
