package Arrays;

// Sub-Arrays :- A continuous part of array.
// total count of sub-arrays in an array :- n * ( n + 1 ) / 2;  where 'n' is the no.of elements in an array.

public class SubArrays {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        subArrays(arr);
    }

    public static void subArrays(int[] arr) {

        int ts = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total count of Sub-Arrays: " + ts);
    }
}
