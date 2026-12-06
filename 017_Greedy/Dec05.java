import java.util.*;

public class Dec05 {
    // ! ============= LC452. Minimum Number of Arrows to Burst Balloons ============
    
    // ! ============= GFG. Meeting Rooms ============
    

    // ! ============= GFG. Page Faults in LRU ============
    // @ TC --> O(N)
    // @ SC --> O(N)
    public static int pageFaults(int[] pages, int c) {
        int n = pages.length;
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!set.contains(pages[i])) {
                count++;
                set.add(pages[i]);

                if (set.size() > c) {
                    int elem = set.iterator().next();
                    set.remove(elem);
                }
            } else {
                set.remove(pages[i]);
                set.add(pages[i]);
            }
        }
        return count;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. GFG. Page Faults in LRU ✅
// 2. 