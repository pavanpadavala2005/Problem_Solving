import java.util.*;

public class Dec03 {
    // ! ============= GFG. Maximum Meetings in One Room ============
    // @ TC --> O(N + ( N log N )+ N + (R log R)) --> Creating Matrix + Sort Matrix + Computing Result + Sorting Result
    // @ SC --> O(N * 3) --> for Storing Matrix 
    public static ArrayList<Integer> maxMeetings(int[] start, int[] finish) {
        int n = start.length;
        int[][] mat = new int[n][3];
        for (int i = 0; i < n; i++)
            mat[i] = new int[] { start[i], finish[i], i };

        Arrays.sort(mat, (a, b) -> Integer.compare(a[1], b[1]));

        int st = -1;
        int ed = -1;
        ArrayList<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int pSt = mat[i][0];
            int pEd = mat[i][1];
            int pIdx = mat[i][2];
            if (pSt > ed) {
                res.add(pIdx + 1);
                st = pSt;
                ed = pEd;
            }
        }
        Collections.sort(res);
        return res;
    }

    // ! ============= GFG. Job Sequencing Problem ============
    // @ TC --> O(N + N log N + N)
    // @ SC --> O(N * 2 + Max(deadline))
    // * Which Might get TLE because of Nested While loop,  Which will be solved by DSU (Disjoint Set Union)
    // TODO: Fix Time Complexity (DSU)
    public static ArrayList<Integer> jobSequencingBrute(int[] deadline, int[] profit) {
        int n = deadline.length;
        int[][] match = new int[n][2];
        int maxi = 0;
        for (int i = 0; i < n; i++) {
            match[i] = new int[] { deadline[i], profit[i] };
            maxi = Math.max(maxi, deadline[i]);
        }

        Arrays.sort(match, (a, b) -> Integer.compare(b[1], a[1]));
        int[] time = new int[maxi];
        int count = 0;
        int totalProfit = 0;

        for (int i = 0; i < n; i++) {
            int end = match[i][0] - 1;
            int amt = match[i][1];

            while (end >= 0 && time[end] != 0)
                end--;
            if (end >= 0) {
                count++;
                totalProfit += amt;
                time[end] = 1;
            }
        }
        return new ArrayList<>(Arrays.asList(count, totalProfit));
    }

    // ! ============= LC45. Jump Game II ============
    // @ TC --> O(N)
    // @ SC --> O(1)
    public static int jumpII(int[] nums) {
        int n = nums.length;
        int l = 0;
        int r = 0;
        int jumps = 0;
        while (r < n - 1) {
            int longest = 0;
            for (int i = l; i <= r; i++)
                longest = Math.max(longest, i + nums[i]);
            jumps++;
            l = r + 1;
            r = longest;
            System.out.println(l + " " + r);
        }
        return jumps;
    }
}
// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC45. Jump Game II ✅
// 2. GFG. Job Sequencing Problem ✅
// 3. GFG. Maximum Meetings in One Room ✅