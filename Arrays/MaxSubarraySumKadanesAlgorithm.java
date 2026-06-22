package Arrays;

public class MaxSubarraySumKadanesAlgorithm {

    public static void main(String[] args) {
        int[] arr = {-2, -3, -4, -2, -5, -3};
        System.out.println(kadanes(arr));
    }

    /*  Kadane's Algorithm is a dynamic programming approach used to find the maximum sum contiguous subarray
        in linear time O(n) by maintaining the current subarray sum and resetting it whenever it becomes negative. */

    private static int kadanes(int[] arr) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        for (int i = 0; i < arr.length; i++) {
            cs += arr[i];
            ms = Math.max(cs, ms);
            if (cs < 0) cs = 0;
        }
        return ms;
    }
}
