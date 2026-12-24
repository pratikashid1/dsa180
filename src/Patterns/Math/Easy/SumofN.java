package Patterns.Math.Easy;

public class SumofN {

    public static int findSum(int n) {
        if(n == 1)
            return 1;
        return n + findSum(n - 1);

        /* using formula
        int sum = n * (n + 1) / 2; */
    }

    static void main(String[] args) {
        int n = 5;
        System.out.print(findSum(n));
    }
}
