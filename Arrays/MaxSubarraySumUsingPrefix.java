package Arrays;

public class MaxSubarraySumUsingPrefix {
    public static void main(String[] args) {

//        int[] arr = {2,4,6,8,10};
        int[] arr = {-2, -3, 4, -1, -2, 1, 5, -3};

        System.out.println(maxSubarraySum(arr));
        System.out.println(maxSum2(arr));
    }


    // prefix sum method
    private static int maxSubarraySum(int[] arr) {     // time complexity n^2
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            currSum = 0;
            for (int j = i; j < arr.length; j++) {
                currSum = i == 0 ? prefix[j] : prefix[j] - prefix[i - 1];

                if (maxSum < currSum)
                    maxSum = currSum;
            }
        }
        return maxSum;
    }


    // running sum method
    private static int maxSum2(int[] arr) {            // time complexity (n^2)
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (max < sum) {
                    max = sum;
                }
            }
        }
        return max;
    }
}


// both function have same time complexity but prefix sum needs extra space for prefix arr while second approach
// not requires any extra space, therefore second one is more preferable as compare to first one
