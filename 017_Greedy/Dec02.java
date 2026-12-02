import java.util.*;

public class Dec02 {
    // ! ============= LC55. Jump Game I ============
    // @ TC --> O(N)
    // @ SC --> O(1) 
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int maxi = 0;
        for (int i = 0; i < n && maxi < n - 1; i++) {
            if (i > maxi)
                return false;
            maxi = Math.max(maxi, i + nums[i]);
        }
        return true;
    }

    // ! ============= GFG. Shortest Job first ============
    // @ TC --> O(N log N + N)
    // @ SC --> O(1)
    public static int solve(int bt[]) {
        int n = bt.length;
        Arrays.sort(bt);
        int time = 0;
        int wt = 0;
        for (int i = 0; i < n; i++) {
            wt += time;
            time += bt[i];
        }
        return Math.floorDiv(wt, n);
    }

    // ! ============= GFG. Bus Ticket Change ============
    // @ TC --> O(N)
    // @ SC --> O(1)
    public static boolean canServe(int[] arr) {
        int n = arr.length;
        int five = 0;
        int ten = 0;

        for (int i = 0; i < n; i++) {
            int coin = arr[i];

            if (coin == 5)
                five++;
            else if (coin == 10) {
                if (five >= 1) {
                    ten++;
                    five--;
                } else
                    return false;
            } else {
                if (ten >= 1 && five >= 1) {
                    ten--;
                    five--;
                } else if (five >= 3)
                    five -= 3;
                else
                    return false;
            }
        }
        return true;
    }

    // ! ============= GFG. Minimum Coins of 1, 2, 5 and 10 ============
    // @ TC --> O(1)
    // @ SC--> O(1)
    public static int findMin(int n) {
        int count = 0;
        if (n >= 10) {
            count += n / 10;
            n = n % 10;
        }

        if (n >= 5) {
            count += n / 5;
            n = n % 5;
        }

        if (n >= 2) {
            count += n / 2;
            n = n % 2;
        }

        count += n;

        return count;
    }

    // ! ============= LC455. Assign Cookies ============
    // @ TC --> O(N log N + M log M + max(N,M))
    // @ SC --> O(1)
    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int n = g.length;
        int m = s.length;
        int i = 0;
        int j = 0;

        int count = 0;
        while (i < n && j < m) {
            if (g[i] <= s[j]) {
                count++;
                i++;
            }
            j++;
        }
        return count;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC455. Assign Cookies ✅
// 2. GFG. Minimum Coins of 1, 2, 5 and 10 ✅
// 3. GFG. Bus Ticket Change ✅
// 4. GFG. Shortest Job first ✅
// 5. LC55. Jump Game I ✅