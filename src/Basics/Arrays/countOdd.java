package Basics.Arrays;

public class countOdd {
    static int printCountOdd(int arr[], int n) {
        int cnt = 0;

        for(int i = 0; i < n; i++) {
            if(arr[i] % 2 != 0) cnt++;
        }

        return cnt;
    }

    static void main(String[] args) {
        int n = 5;
        int arr[] = {1, 2, 3, 4, 5};
        System.out.print(printCountOdd(arr, n));
    }
}
