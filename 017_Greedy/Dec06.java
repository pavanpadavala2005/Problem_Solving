import java.util.Arrays;
import java.util.Comparator;

public class Dec06 {
    // ! ============= LC452. Minimum Number of Arrows to Burst Balloons ============
    // ! ============= LC1094. Car Pooling ============
    public static boolean carPooling(int[][] trips, int capacity) {
        int n = trips.length;
        Arrays.sort(trips, Comparator.comparingInt(a -> a[1]));
        int sum = 0;
        sum += trips[0][0];
        int j = 0;
        for (int i = 1; i < n; i++) {
            sum += trips[i][0];
            if (sum > capacity)
                return false;
            while (j < i && trips[j][2] <= trips[i][2]) {
                sum -= trips[j][0];
                j++;
            }
        }
        return true;
    }

    // ! ============= GFG. Meeting Rooms II ============
    // @ TC --> O(N log N + N log N + 2N)
    // @ SC --> O(1)
    public static int minMeetingRooms(int[] start, int[] end) {
        Arrays.sort(start);
        Arrays.sort(end);

        int n = start.length;
        int i = 0, j = 0;
        int ans = 0;
        int count = 0;
        while (i < n && j < n) {
            if (start[i] < end[j]) {
                count++;
                i++;
            } else {
                count--;
                j++;
            }
            ans = Math.max(ans, count);
        }

        return ans;
    }

    // ! ============= GFG. Meeting Rooms ============
    public static boolean canAttend(int[][] arr) {
        // @ TC --> O(N log N + N)
        // @ SC --> O(1)
        int n = arr.length;
        Arrays.sort(arr, Comparator.comparing(a -> a[1]));
        int ed = -1;
        for (int i = 0; i < n; i++) {
            if (ed > arr[i][0])
                return false;
            ed = arr[i][1];
        }

        return true;
    }

    // ! ============= GFG. Activity Selection ============
    // @ TC --> O(N log N + N)
    // @ SC --> O(N * 2)
    public static int activitySelection(int[] start, int[] finish) {
        int n = start.length;
        int[][] mat = new int[n][2];
        for (int i = 0; i < n; i++)
            mat[i] = new int[] { start[i], finish[i] };

        Arrays.sort(mat, Comparator.comparingInt(a -> a[1]));
        int ed = -1;

        int count = 0;
        for (int i = 0; i < n; i++) {
            if (mat[i][0] > ed) {
                count++;
                ed = mat[i][1];
            }
        }
        return count;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. GFG. Activity Selection ✅
// 2. GFG. Meeting Rooms ✅
// 3. GFG. Meeting Rooms II ✅