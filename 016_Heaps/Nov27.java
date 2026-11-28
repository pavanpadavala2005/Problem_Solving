import java.util.*;

public class Nov27 {

    // ! =============== LC23. Merge k Sorted Lists ================
    // @ TC--> O(N*M log N*M)
    // @ SC --> O(N*M)
    public static ListNode mergeKListsBetter(ListNode[] lists) {
        int n = lists.length;
        if (n <= 0)
            return null;

        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (int i = 0; i < n; i++) {
            ListNode temp = lists[i];
            while (temp != null) {
                pq.offer(temp);
                temp = temp.next;
            }
        }

        ListNode res = new ListNode(-1);
        ListNode dummy = res;
        while (!pq.isEmpty()) {
            dummy.next = pq.poll();
            dummy = dummy.next;
        }

        dummy.next = null;
        return res.next;
    }

    // @ TC --> O(N * M) --> where N is Length of Array, M is Size of every Merged List
    // @ SC --> O(1) 
    public static ListNode mergeKListsBrute(ListNode[] lists) {
        int n = lists.length;
        if (n <= 0)
            return null;
        ListNode head = null;
        for (int i = 0; i < n; i++)
            head = merge(head, lists[i]);
        return head;
    }

    public static ListNode merge(ListNode p, ListNode q) {
        ListNode newList = new ListNode(-1);
        ListNode dummy = newList;
        while (p != null && q != null) {
            if (p.val <= q.val) {
                dummy.next = p;
                p = p.next;
            } else {
                dummy.next = q;
                q = q.next;
            }
            dummy = dummy.next;
        }
        if (p == null)
            dummy.next = q;
        else
            dummy.next = p;
        return newList.next;
    }

    // ! ============= LC703. Kth Largest Element in a Stream ============
    // @ TC --> O(N log N)
    // @ SC --> O(N)    
    public class KthLargest {
        PriorityQueue<Integer> pq;
        int k;

        public KthLargest(int k, int[] nums) {
            this.pq = new PriorityQueue<>();
            this.k = k;

            for (int i : nums) {
                this.pq.offer(i);
                if (this.pq.size() > k)
                    this.pq.poll();
            }
        }

        public int add(int val) {
            this.pq.offer(val);
            if (this.pq.size() > this.k)
                this.pq.poll();
            return this.pq.peek();
        }
    }
    // ! ============= LC451. Sort Characters By Frequency ============
    // @ TC --> O(N + 256 log(freq) + K) -->     putting in Map + Map to Priority Queue + Taking Out of Priority Queue
    // @ SC --> O(256 + freq)
    //* Where freq = number of Unique elements 

    public String frequencySortBetter(String s) {
        int[] map = new int[256];
        int n = s.length();

        for (int i = 0; i < n; i++) {
            map[(int) s.charAt(i)]++;
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[1] - a[1]);

        for (int i = 0; i < 256; i++) {
            if (map[i] > 0)
                pq.offer(new int[] { i, map[i] });
        }

        StringBuilder sb = new StringBuilder();

        while (!pq.isEmpty()) {
            int[] elem = pq.poll();

            char ch = (char) elem[0];
            int count = elem[1];
            for (int i = 0; i < count; i++)
                sb.append(ch);
        }

        return sb.toString();
    }
    // @ TC --> O(N + freq log(freq) + K) --> putting in Map + Map to Priority Queue + Taking Out of Priority Queue
    // @ SC --> O(freq + freq)
    //* Where freq = number of Unique elements 

    public String frequencySort(String s) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            int ch = (int) s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[1] - a[1]);

        for (int i : map.keySet())
            pq.offer(new int[] { i, map.get(i) });

        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            int[] elem = pq.poll();

            char ch = (char) elem[0];
            int count = elem[1];
            for (int i = 0; i < count; i++)
                sb.append(ch);
        }

        return sb.toString();
    }

    // ! ============= LC347. Top K Frequent Elements ============
    // @ TC --> O(N + O(freq log (freq)) + log K) --> adding to Map + Map to Priority Queue + Taking from Priority Queue 
    // where freq = the number of Unique elements 
    // @ SC --> O(N + N) --> Map + result ( Ignorable )
    public record Pair(String word, int count) {
    }

    public static List<String> topKFrequent(String[] words, int k) {

        HashMap<String, Integer> map = new HashMap<>();
        for (String s : words)
            map.put(s, map.getOrDefault(s, 0) + 1);

        // PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> {
        //     if (a.count == b.count)
        //         return a.word.compareTo(b.word);
        //     return b.count - a.count;
        // });
        PriorityQueue<Pair> pq = new PriorityQueue<>(new Comparator<Pair>() {
            @Override
            public int compare(Pair a, Pair b) {
                if (a.count == b.count)
                    return a.word.compareTo(b.word);
                return b.count - a.count;
            }
        });

        for (String s : map.keySet())
            pq.offer(new Pair(s, map.get(s)));

        List<String> res = new ArrayList<>();

        for (int i = 0; i < k; i++)
            res.add(pq.poll().word);
        return res;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC347. Top K Frequent Elements ✅
// 2. LC451. Sort Characters By Frequency ✅
// 3. LC703. Kth Largest Element in a Stream ✅
// 4. LC23. Merge k Sorted Lists ✅