
import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {
        // char[][] grid = {
        //         // { '1', '1', '1', '1', '0' },
        //         // { '1', '1', '0', '1', '0' },
        //         // { '1', '1', '0', '0', '0' },
        //         // { '0', '0', '0', '0', '0' }

        //         { '1', '1', '0', '0', '0' },
        //         { '1', '1', '0', '0', '0' },
        //         { '0', '0', '1', '0', '0' },
        //         { '0', '0', '0', '1', '1' }
        // };

        // System.out.println(Dec31.numIslands(grid));

        // ArrayList<String> grid = new ArrayList<>();

        // int[][] mat = {
        //         { 1, 0, 0 },
        //         { 0, 2, 0 },
        //         { 0, 1, 1 },
        // };

        // printMatrix(Dec31.floodFill(mat, 1, 1, 100));

        // int[][] grid = {
        //         { 0, 1, 0, 0 },
        //         { 1, 1, 1, 0 },
        //         { 0, 1, 0, 0 },
        //         { 1, 1, 0, 0 },
        // };

        // System.out.println(Dec31.islandPerimeterBetter(grid));

        // int[][] grid = {
        //         // { 2, 1, 1, 0, 1, 1, 1, 0, 1 },
        //         // { 1, 0, 1, 1, 1, 0, 1, 1, 1 },
        //         // { 1, 1, 1, 0, 0, 1, 1, 0, 1 },
        //         // { 0, 1, 0, 1, 1, 1, 0, 1, 1 },
        //         // { 1, 1, 1, 1, 2, 1, 1, 1, 0 },
        //         // { 1, 0, 1, 1, 1, 0, 1, 1, 1 },
        //         // { 1, 1, 0, 0, 1, 1, 1, 0, 1 },
        //         // { 0, 1, 1, 1, 1, 0, 1, 1, 1 },
        //         // { 1, 1, 1, 0, 1, 1, 1, 1, 1 },
        //         { 2, 1, 1 },
        //         { 1, 1, 1 },
        //         { 1, 0, 1 },
        // };

        // System.out.println(Jan01.orangesRotting(grid));
        // int[][] mat = {
        //         { 1, 5 },
        //         { 1, 4, 6 },
        //         { 3 },
        //         { 2, 7 },
        //         { 3, 7 },
        //         { 5, 6 } };

        // System.out.println(Jan01.isCycle2(GraphUtils.getAdjList(mat)));

        // int[][] mat = {
        //         { 0, 0, 0 },
        //         { 0, 1, 0 },
        //         { 1, 1, 1, },
        // };

        // printMatrix(Jan01.updateMatrix(mat));

        // ! ============= Jan 02 Problems ============

        // int[][] grid = {
        //         { 0, 1, 1, 0 },
        //         { 1, 1, 0, 0 },
        //         { 0, 0, 1, 1 }
        // };

        // printMatList(Jan02.nearest(grid));

        // char[][] mat = {
        //         { 'X', 'X', 'X', 'X', 'X' },
        //         { 'X', 'O', 'X', 'O', 'X' },
        //         { 'O', 'X', 'X', 'X', 'X' },
        //         { 'X', 'O', 'X', 'O', 'O' },
        //         { 'X', 'X', 'X', 'X', 'X' },
        // };

        // Jan02.solveOptimal(mat);

        // printMatrix(mat);
        int[][] grid = {
                { 0, 1, 0, 0 },
                { 0, 0, 1, 0 },
                { 0, 1, 1, 0 },
                { 0, 0, 0, 0 }
        };
        System.out.println(Jan02.numEnclaves(grid));

    }

    public static void printMatrix(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++)
                System.out.print(mat[i][j] + " ");
            System.out.println();
        }
    }

    public static void printMatrix(char[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++)
                System.out.print(mat[i][j] + " ");
            System.out.println();
        }
    }

    public static void printMatList(ArrayList<ArrayList<Integer>> mat) {
        for (int i = 0; i < mat.size(); i++) {
            for (int j = 0; j < mat.get(i).size(); j++)
                System.out.print(mat.get(i).get(j) + " ");
            System.out.println();
        }
    }
}
