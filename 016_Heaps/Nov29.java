import java.util.*;

public class Nov29 {
    // ! ============= GFG. Maximum Product Subarray ============ 
    // @ TC --> O(N log N)
    // @ SC --> O(N)
    public static int minProduct(int nums[], int k) {
        long MOD = 1000000007;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int i : nums) {
            pq.offer(i);
            if (pq.size() > k)
                pq.poll();
        }
        long res = 1;
        while (!pq.isEmpty())
            res = (res * pq.poll()) % MOD;
        return (int) (res % MOD);
    }

    // ! ============= GFG. Maximum Sum Combination ============ 
    // @ TC --> O(N log K)
    // @ SC --> O(N + N)
    public ArrayList<Integer> topKSumPairsOptimal(int[] a, int[] b, int k) {
        int n = a.length;
        Arrays.sort(a);
        Arrays.sort(b);
        reverse(a);
        reverse(b);

        HashSet<String> set = new HashSet<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> y[0] - x[0]);

        int[] first = new int[] { a[0] + b[0], 0, 0 };
        pq.offer(first);
        set.add(0 + "," + 0);

        ArrayList<Integer> res = new ArrayList<>();

        while (res.size() < k && !pq.isEmpty()) {
            int[] elem = pq.poll();
            int i = elem[1];
            int j = elem[2];

            res.add(elem[0]);

            if (i + 1 < n && !set.contains((i + 1) + "," + j)) {
                pq.offer(new int[] { a[i + 1] + b[j], i + 1, j });
                set.add((i + 1) + "," + j);
            }

            if (j + 1 < n && !set.contains(i + "," + (j + 1))) {
                pq.offer(new int[] { a[i] + b[j + 1], i, j + 1 });
                set.add(i + "," + (j + 1));
            }
        }
        return res;
    }

    public static ArrayList<Integer> topKSumPairsBetter(int[] a, int[] b, int k) {
        int n = a.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                pq.offer(a[i] + b[j]);
                if (pq.size() > k)
                    pq.poll();
            }
        }
        ArrayList<Integer> res = new ArrayList<>();
        while (!pq.isEmpty())
            res.add(pq.poll());
        return res;
    }

    private void reverse(int[] nums) {
        int i = 0;
        int j = nums.length - 1;
        while (i < j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }

    // ! ============= GFG. Min Cost to Connect Ropes ============
    // @ TC --> O(N log N + N log N) --> putting into Priority Queue + Popping form Queue( relatively Size reduce by 1 every time)
    // @ SC --> O(N)
    public static int minCostBetter(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i : nums)
            pq.offer(i);

        int sum = 0;

        while (pq.size() > 1) {
            int e1 = pq.poll();
            int e2 = pq.poll();

            sum += (e1 + e2);

            pq.offer(e1 + e2);
        }
        return sum;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. GFG. Min Cost to Connect Ropes ✅
// 2. GFG. Maximum Sum Combination ✅
// 3. GFG.Maximum Product Subarray ✅