
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Dec13 {
    // ! ============= LC179. Largest Number ============
    // @ TC --> O(N + N log N + N)
    // @ SC --> O(N)
    public static String largestNumber(int[] nums) {
        int n = nums.length;

        String[] elems = new String[n];
        for (int i = 0; i < n; i++)
            elems[i] = Integer.toString(nums[i]);

        Arrays.sort(elems, (a, b) -> b.concat(a).compareTo(a.concat(b)));
        if (elems[0].equals("0"))
            return "0";

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++)
            sb.append(elems[i]);

        String res = sb.toString();

        return res;
    }

    // ! ============= LC763. Partition Labels ============
    // @ TC --> O(N + N)
    // @ SC --> O(26)
    public static List<Integer> partitionLabelsOptimal(String s) {
        int n = s.length();
        int[] last = new int[26];
        for (int i = n - 1; i >= 0; i--) {
            int idx = s.charAt(i) - 'a';
            if (last[idx] == 0)
                last[idx] = i;
        }

        List<Integer> res = new ArrayList<>();
        int st = 0;
        int ed = 0;
        for (int i = 0; i < n; i++) {
            if (i > ed) {
                res.add(ed - st + 1);
                st = ed = i;
            }
            int idx = s.charAt(i) - 'a';
            int eIdx = last[idx];
            ed = Math.max(ed, eIdx);
        }
        res.add(ed - st + 1);
        return res;
    }

    // @ TC --> O(N * N)
    // @ SC --> O(1)
    public static List<Integer> partitionLabelsBrute(String s) {
        int n = s.length();
        List<Integer> res = new ArrayList<>();
        int st = 0;
        int ed = 0;
        for (int i = 0; i < n; i++) {
            if (i > ed) {
                res.add(ed - st + 1);
                st = ed = i;
            }
            int idx = i + 1;
            while (idx < n && s.charAt(idx) != s.charAt(i))
                idx++;

            if (idx != n)
                ed = Math.max(idx, ed);
        }
        res.add(ed - st + 1);
        return res;
    }

    // ! ============= LC1710. Maximum Units on a Truck ============
    // @ TC --> O(N log N + N)
    // @ SC --> O(1)
    public static int maximumUnits(int[][] boxTypes, int truckSize) {
        int n = boxTypes.length;
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));
        int res = 0;
        for (int i = 0; i < n; i++) {
            if (truckSize == 0)
                break;
            int[] box = boxTypes[i];
            if (box[0] <= truckSize) {
                res += box[0] * box[1];
                truckSize -= box[0];
            } else {
                res += truckSize * box[1];
                truckSize = 0;
            }
        }
        return res;
    }
}

// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)
// 1. LC179. Largest Number ✅
// 2. LC763. Partition Labels ✅
// 3. LC1710. Maximum Units on a Truck ✅