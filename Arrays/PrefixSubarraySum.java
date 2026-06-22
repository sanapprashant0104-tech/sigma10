package Arrays;

import java.util.Scanner;

// gives the sum of entire array, not max sum of sub array
public class PrefixSubarraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {1,2,3,4,5};

        int start = sc.nextInt();
        int end = sc.nextInt();

        // method 1 :- with for loop
        int sum1 = 0;
        for (int i = start; i <= end; i++) {
            sum1 += arr[i];
        }


        // method 2 :- with prefix subarray sum formula
        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int sum2;
        if (start == 0) {
            sum2 = prefix[end];
        } else {
            sum2 = prefix[end] - prefix[start - 1];
        }

        System.out.println("Subarray sum: " + sum1);
        System.out.println("Subarray sum: " + sum2);
    }
}
