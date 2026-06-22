package Arrays;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        /*
        Binary search works only for sorted array, make sure input is sorted.
         */
        System.out.println("Enter elements: ");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter key: ");
        int key = sc.nextInt();

        int result = findKey(arr, key);

        if (result == -1) {
            System.out.println("Key not found");
        } else {
            System.out.println("Key found at index " + result);
        }
    }

    static int findKey(int[] arr, int key) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end){
            int mid = start + (end - start) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (key < arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }
}
