import java.util.*;

public class Dec04 {
    // ! ============= GFG. Minimum Platforms ============
    // @ TC --> O( 2*(N log N) + 2N )
    // @ SC --> O(1)
    public static int minPlatform(int arr[], int dep[]) {
        int n = arr.length;
        Arrays.sort(arr);
        Arrays.sort(dep);
        int i = 0;
        int j = 0;
        int count = 0;
        int maxStations = 0;
        while (i < n && j < n) {
            if (arr[i] <= dep[j]) {
                i++;
                count++;
            } else {
                j++;
                count--;
            }
            maxStations = Math.max(maxStations, count);
        }
        return maxStations;
    }

    // ! ============= LC56. Merge Intervals ============
    // @ TC --> O(N log N + N)
    // @ SC --> O(N)
    public static int[][] merge(int[][] intervals) {
        int n = intervals.length;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        LinkedList<int[]> merged = new LinkedList<>();
        merged.add(intervals[0]);

        for (int i = 1; i < n; i++) {
            if (intervals[i][0] <= merged.getLast()[1]) {
                int[] top = merged.removeLast();

                top[0] = Math.min(top[0], intervals[i][0]);
                top[1] = Math.max(top[1], intervals[i][1]);

                merged.add(top);
            } else
                merged.addLast(intervals[i]);
        }

        int s = merged.size();
        int[][] res = new int[s][];
        for (int i = 0; i < s; i++)
            res[i] = merged.get(i);
        return res;
    }

    // ! ============= LC57. Insert Interval ============
    // @ TC --> O(N)
    // @ SC --> O(N) Returning Answer 
    public static int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int i = 0;
        ArrayList<int[]> merged = new ArrayList<>();

        while (i < n && intervals[i][1] < newInterval[0])
            merged.add(intervals[i++]);

        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }

        merged.add(newInterval);

        while (i < n && intervals[i][0] > newInterval[1])
            merged.add(intervals[i++]);

        int s = merged.size();
        int[][] res = new int[s][];
        for (int j = 0; j < s; j++)
            res[j] = merged.get(j);
        return res;
    }

    // ! ============= GFG. Minimum Platforms ============
    // ! ============= LC452. Minimum Number of Arrows to Burst Balloons ============

    // ! ============= LC435. Non-overlapping Intervals ============
    // @ TC --> O(N log N + N) --> Sorting + Iterating over Array
    // @ SC --> O(1) --> Using Same Matrix given to US 
    public static int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int count = 0;
        int ed = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int iSt = intervals[i][0];
            int iEd = intervals[i][1];

            if (ed <= iSt) {
                ed = iEd;
                count++;
            }
        }

        return n - count;
    }
}
// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC435. Non-overlapping Intervals ✅
// 2. LC57. Insert Interval ✅
// 3. LC56. Merge Intervals ✅
// 4. GFG. Minimum Platforms ✅