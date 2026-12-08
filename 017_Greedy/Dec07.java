import java.util.Arrays;
import java.util.Comparator;

public class Dec07 {
    // ! ============= LC1094. Car Pooling ============
    // @ TC --> O(N + 1001)
    // @ SC --> O(1001)
    public boolean carPooling(int[][] trips, int capacity) {
        int n = trips.length;
        int[] steps = new int[1001];
        for (int i = 0; i < n; i++) {
            steps[trips[i][1]] += trips[i][0];
            steps[trips[i][2]] -= trips[i][0];
        }

        for (int i = 0; i < 1001; i++) {
            capacity -= steps[i];
            if (capacity < 0)
                return false;
        }
        return true;
    }

}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC1094. Car Pooling ✅