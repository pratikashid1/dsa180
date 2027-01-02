package Basics.Arrays;

public class arraySorted {
    static boolean isArraySorted(int arr[], int n) {
        for(int i = 0; i < n; i++) {
            if(arr[i] > arr[i + 1]) return false;
        }
        return true;
    }

    static void main(String[] args) {
        int n = 4;
        int arr[] = {1, 2, 3, 6, 5};
        System.out.print(isArraySorted(arr, n));
    }
}
