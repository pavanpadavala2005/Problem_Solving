import java.util.*;

public class Dec09 {
    // ! ============= LC452. Minimum Number of Arrows to Burst Balloons ============
    // @ TC --> O(N log N + N)
    // @ SC --> O(1)
    public static int findMinArrowShots(int[][] points) {
        int n = points.length;
        Arrays.sort(points, Comparator.comparingInt(a -> a[0]));
        int count = 1;
        int[] prev = points[0];
        for (int i = 1; i < n; i++) {
            int[] curr = points[i];
            if (curr[0] > prev[1]) {
                count++;
                prev = curr;
            } else {
                prev[0] = Math.max(prev[0], curr[0]);
                prev[1] = Math.min(prev[1], curr[1]);
            }
        }
        return count;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC452. Minimum Number of Arrows to Burst Balloons ✅