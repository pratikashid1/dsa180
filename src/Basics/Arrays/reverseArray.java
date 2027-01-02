
package Basics.Arrays;

public class reverseArray {

    static void printReverseArray(int arr[], int n) {
        int start = 0;
        int end = n - 1;

        while (start < end) {

            // Swap elements
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        // Print reversed array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int n = 5;
        int arr[] = {1, 2, 3, 4, 5};

        printReverseArray(arr, n);
    }
}
