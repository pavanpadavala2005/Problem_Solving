
import java.util.Arrays;

public class Dec10 {
    // ! ============= LC179. Largest Number ============

    public static String largestNumber(int[] nums) {
        int n = nums.length;

        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++)
            arr[i] = nums[i];

        Arrays.sort(arr, (a, b) -> getElemsFront(b, a) - getElemsFront(a, b));

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++)
            sb.append(Integer.toString(arr[i]));

        return sb.toString();
    }

    public static int getElemsFront(int num1, int num2) {
        int n = 1;
        int temp = num2;
        while (temp > 0) {
            temp = temp / 10;
            n = n * 10;
        }

        n = n / 10;
        temp = num2;

        while (temp > 0) {
            int first = temp / n;
            num1 = num1 * 10 + first;
            temp = temp % n;
            n = n / 10;
        }

        while (num2 % 10 == 0) {
            num1 = num1 * 10;
            num2 = num2 / 10;
        }
        return num1;
    }
}
// ! Target Min -> 2 , Max -> 5 (Quality Problems Only)