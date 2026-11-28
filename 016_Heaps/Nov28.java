import java.util.*;

public class Nov28 {
    // ! ============= LC846. Hand of Straights ============
    // @ TC --> O(N log N + N) --> Putting into TreeMap + Retrieving From Map
    // @ SC --> O(N)
    public boolean isNStraightHandBrute(int[] nums, int k) {
        int n = nums.length;
        if (n % k != 0)
            return false;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int i : nums)
            map.put(i, map.getOrDefault(i, 0) + 1);

        while (!map.isEmpty()) {
            int key = map.firstKey();
            for (int i = 0; i < k; i++) {
                if (i < k - 1 && !map.containsKey(key + 1))
                    return false;
                else {
                    map.put(key, map.get(key) - 1);
                    if (map.get(key) == 0)
                        map.remove(key);
                }
                key = key + 1;
            }
        }
        return true;
    }

    // ! ============= LC621. Task Scheduler ============
    // TODO:
    public static int leastIntervalBetter(char[] tasks, int n) {
        return -1;
    }
    // TODO:

    // @ TC --> O(N + N log N + N log N )
    // @ SC --> O(26 + N)
    public static int leastIntervalBrute(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char i : tasks)
            freq[i - 'A']++;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (a[2] == b[2]) {
                        if (a[1] == b[1])
                            return a[0] - b[0];
                        return a[1] - b[1];
                    }
                    return a[2] - b[2];
                });

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0)
                pq.offer(new int[] { i, freq[i], 0 });
        }

        int count = 0;
        while (!pq.isEmpty()) {
            if (pq.peek()[2] <= count) {
                int[] elem = pq.poll();
                int val = elem[1];
                int time = elem[2];
                if (val - 1 > 0)
                    pq.offer(new int[] { elem[0], val - 1, time + n + 1 });

            }
            count++;
        }
        return count;
    }

    // ! ============= GFG. Replace Elements by Ranks ============
    // @ TC --> O(N log N)
    // @ SC --> O(N*2)
    public static void replaceWithRank(int[] nums) {
        int n = nums.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (a[0] == b[0])
                        return a[1] - b[1];
                    return a[0] - b[0];
                });

        for (int i = 0; i < n; i++)
            pq.offer(new int[] { nums[i], i });

        int rank = 0;
        while (!pq.isEmpty()) {
            int[] elem = pq.poll();
            nums[elem[1]] = rank++;
        }
    }

    // ! ============= LC1331. Rank Transform of an Array ============
    // @ TC --> O(N log N)
    // @ SC --> O(N*2)
    public static int[] arrayRankTransform(int[] nums) {
        int n = nums.length;
        if (n <= 0)
            return new int[] {};

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 0; i < n; i++)
            pq.offer(new int[] { nums[i], i });

        int rank = 1;
        int prev = pq.peek()[0];
        while (!pq.isEmpty()) {
            int[] elem = pq.poll();
            int val = elem[0];
            int idx = elem[1];

            if (val == prev)
                nums[idx] = rank;
            else
                nums[idx] = ++rank;
            prev = val;
        }
        return nums;
    }

    // ! ============= GFG. Nearly Sorted ============
    // @ TC --> O(N log K+1) --> We are maintaining Heap of Size K
    // @ SC --> O(K+1)
    public static void nearlySorted(int[] nums, int k) {
        int n = nums.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < Math.min(n, k + 1); i++)
            pq.offer(nums[i]);

        int idx = 0;

        for (int i = k + 1; i < n; i++) {
            nums[idx++] = pq.poll();
            pq.offer(nums[i]);
        }

        while (!pq.isEmpty())
            nums[idx++] = pq.poll();
    }

    // ! ============= GFG. Check k Sorted ============
    // @ TC --> O(N log N) + O(N log N)
    // @ SC --> O(N) 
    public static boolean isKSortedArrayBetter(int[] nums, int k) {
        int n = nums.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < n; i++) {
            pq.offer(new int[] { nums[i], i });
        }
        int idx = 0;
        while (!pq.isEmpty()) {
            int[] elem = pq.poll();
            if (Math.abs(elem[1] - idx) > k)
                return false;
            idx++;
        }
        return true;
    }

    // @ TC --> O(N + N log N + N) --> putting in to map + putting into Priority Queue + Popping from Queue
    // @ SC --> O(N + N)
    public static boolean isKSortedArrayBrute(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++)
            map.put(nums[i], i);

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i : nums)
            pq.offer(i);

        int j = 0;
        while (!pq.isEmpty()) {
            int elem = pq.poll();
            if (Math.abs(map.get(elem) - j) > k)
                return false;
            j++;
        }
        return true;
    }
}
// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. GFG. Check k Sorted ✅
// 2. GFG. Nearly Sorted ✅
// 3. LC1331. Rank Transform of an Array ✅
// 4. GFG. Replace Elements by Ranks ✅
// 5. LC621. Task Scheduler ✅
// 6. LC846. Hand of Straights ✅