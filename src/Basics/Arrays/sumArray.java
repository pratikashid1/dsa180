package Basics.Arrays;

public class sumArray {
    static int printSumArray(int arr[], int n) {
        int sum = 0;

        for(int i = 0; i < n; i++) {
            sum += arr[i];
        }

        return sum;
    }

    static void main(String[] args) {
        int n = 5;
        int arr[] = {1, 2, 3, 4, 5};
        System.out.print(printSumArray(arr, n));
    }
}
