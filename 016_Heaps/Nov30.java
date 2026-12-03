import java.util.*;

public class Nov30 {
    // TODO: Solve The Problem
    // ! ============= LC1632. Rank Transform of a Matrix ============
    // ! ============= LC355. Design Twitter ============
    // ! ============= LC3478. Choose K Elements With Maximum Sum ============
    // TODO: Solve The Problem

    // ! ============= LC2155. All Divisions With the Highest Score of a Binary Array ============
    // @ TC --> O(N + N)
    // @ SC --> O(1)
    public List<Integer> maxScoreIndices(int[] nums) {
        int left = 0;
        int right = 0;

        for (int i : nums)
            if (i == 1)
                right++;
        ArrayList<Integer> res = new ArrayList<>();
        int maxi = right;
        res.add(0);
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1)
                right--;
            else
                left++;

            int sum = left + right;

            if (sum > maxi) {
                maxi = sum;
                res.clear();
                res.add(i + 1);
            } else if (sum == maxi) {
                res.add(i + 1);
            }
        }
        return res;
    }

    // @ TC --> O(N + N log N + K)
    // @ SC --> O(N)
    public static List<Integer> maxScoreIndicesBrute(int[] nums) {
        int left = 0;
        int right = 0;
        for (int i : nums)
            if (i == 1)
                right++;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        pq.offer(new int[] { left + right, 0 });
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1)
                right--;
            if (nums[i] == 0)
                left++;
            pq.offer(new int[] { left + right, i + 1 });
        }
        ArrayList<Integer> res = new ArrayList<>();
        int[] top = pq.poll();
        while (!pq.isEmpty() && pq.peek()[0] == top[0])
            res.add(pq.poll()[1]);
        res.add(top[1]);
        return res;
    }

    // ! ============= LC659. Split Array into Consecutive Subsequences ============
    // @ TC --> O(N + N log N + N)
    // @ SC --> O(N + N)
    public static boolean isPossibleBrute(int[] nums) {
        int n = nums.length;
        if (n < 3)
            return false;

        HashMap<Integer, Integer> map = new HashMap<>();
        HashMap<Integer, Integer> req = new HashMap<>();
        for (int i : nums)
            map.put(i, map.getOrDefault(i, 0) + 1);

        for (int i = 0; i < n; i++) {
            int elem = nums[i];
            if (map.getOrDefault(elem, 0) < 1)
                continue;

            if (req.containsKey(elem)) {
                req.put(elem, req.get(elem) - 1);
                if (req.get(elem) <= 0)
                    req.remove(elem);

                map.put(elem, map.get(elem) - 1);
                if (map.get(elem) <= 0)
                    map.remove(elem);

                req.put(elem + 1, req.getOrDefault(elem + 1, 0) + 1);

            } else {
                boolean check = true;
                for (int j = 0; j < 3; j++)
                    check = check && map.getOrDefault(elem + j, 0) > 0;

                if (!check)
                    return false;
                for (int e : new int[] { elem, elem + 1, elem + 2 }) {
                    map.put(e, map.get(e) - 1);
                    if (map.get(e) <= 0)
                        map.remove(e);
                }
                req.put(elem + 3, req.getOrDefault(elem + 3, 0) + 1);
            }
        }
        return true;
    }

}
// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC659. Split Array into Consecutive Subsequences ✅
// 2. LC2155. All Divisions With the Highest Score of a Binary Array ✅