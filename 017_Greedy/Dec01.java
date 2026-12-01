import java.util.*;

public class Dec01 {
    // ! ============= GFG. Fractional Knapsack ============
    // @ TC --> O(N log N + O N log N)
    // @ SC --> O(N * 2)
    public static double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        int n = val.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Double.compare((double) b[0] / b[1], (double) a[0] / a[1]));

        for (int i = 0; i < n; i++)
            pq.offer(new int[] { val[i], wt[i] });

        double cost = 0.0d;
        while (capacity > 0 && !pq.isEmpty()) {
            int[] elem = pq.poll();
            if (elem[1] >= capacity) {
                cost += ((double) capacity / elem[1]) * elem[0];
                capacity -= elem[1];
            } else {
                cost += elem[0];
                capacity -= elem[1];
            }
        }
        return cost;
    }

    // ! ============= GEN. Print All Pairs ============
    // @ TC --> O(N1 + N1*M1 log N1)
    // @ SC --> O(N1*M1)
    public static void printPairs(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 0; i < n; i++)
            pq.offer(new int[] { nums1[i] + nums2[0], i, 0 });
        while (!pq.isEmpty()) {
            int[] elem = pq.poll();
            int i = elem[1];
            int j = elem[2];
            System.out.println(elem[0] + " " + i + " " + j);
            if (j + 1 < m)
                pq.offer(new int[] { nums1[i] + nums2[j + 1], i, j + 1 });
        }
    }

    // ! ============= LC373. Find K Pairs with Smallest Sums ============
    public List<List<Integer>> kSmallestPairsBetter(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int m = nums2.length;
        List<List<Integer>> res = new ArrayList<>();
        if (n == 0 || n == 0 || k == 0)
            return res;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < Math.min(n, k); i++)
            pq.offer(new int[] { nums1[i] + nums2[0], i, 0 });

        while (res.size() < k && !pq.isEmpty()) {
            int[] elem = pq.poll();
            int i = elem[1];
            int j = elem[2];

            res.add(new ArrayList<>(Arrays.asList(nums1[i], nums2[j])));

            if (j + 1 < m)
                pq.offer(new int[] { nums1[i] + nums2[j + 1], i, j + 1 });
        }
        return res;
    }

    public List<List<Integer>> kSmallestPairsBrute(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int m = nums2.length;
        List<List<Integer>> res = new ArrayList<>();

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        Set<String> set = new HashSet<>();

        pq.offer(new int[] { nums1[0] + nums2[0], 0, 0 });
        set.add(0 + "," + 0);

        while (res.size() < k && !pq.isEmpty()) {
            int[] elem = pq.poll();
            int i = elem[1];
            int j = elem[2];

            res.add(new ArrayList<>(Arrays.asList(nums1[i], nums2[j])));

            if (i + 1 < n && !set.contains((i + 1) + "," + j)) {
                pq.offer(new int[] { nums1[i + 1] + nums2[j], i + 1, j });
                set.add((i + 1) + "," + j);
            }

            if (j + 1 < m && !set.contains(i + "," + (j + 1))) {
                pq.offer(new int[] { nums1[i] + nums2[j + 1], i, j + 1 });
                set.add(i + "," + (j + 1));
            }
        }
        return res;
    }

    // ! ============= GFG. Optimal File Merge ============
    // @ TC --> O(N + N log N)
    // @ SC --> O(N)
    public static int minComputation(int[] nums) {
        int res = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i : nums)
            pq.offer(i);
        while (pq.size() > 1) {
            int sum = pq.poll() + pq.poll();
            pq.offer(sum);
            res += sum;
        }
        return res;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. GFG. Optimal File Merge ✅
// 2. LC373. Find K Pairs with Smallest Sums ✅
// 3. GEN. Print All Pairs ✅
// 4. GFG. Fractional Knapsack ✅