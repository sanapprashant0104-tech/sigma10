package Arrays;

public class MaxSubarraySum {
    public static void main(String[] args) {
//        int[] arr = {2,4,6,8,10};
        int[] arr = {-2, -3, 4, -1, -2, 1, 5, -3};
        maxSubarraySum(arr);
    }

    public static void maxSubarraySum(int[] arr) {
        int currSum = 0;     // version 1  :- declare and initialize in wider scope

        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                currSum = 0;   // version 1  :- reset here

//                int currSum = 0;      // version 2  :- declare and initialize directly inside loop where it is needed

                for (int k = i; k <= j; k++) {
                    currSum += arr[k];
                }
                System.out.println(currSum);
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.print("Max sum of sub array : " + maxSum);
    }
}


// time complexity - (n)^3  --very bad time complexity