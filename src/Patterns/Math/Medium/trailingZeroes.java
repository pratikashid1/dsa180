package Patterns.Math.Medium;

public class trailingZeroes {

    public static int factorial(int n) {
        int fact = 1;

        for(int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    public static int printZeros(int n) {
        int fact = factorial(n);
        int count = 0;

        while(fact % 10 == 0) {
            count++;
            fact /= 10;
        }

        return count;
    }

    static void main(String[] args) {
        int n = 5;
        System.out.print(printZeros(n));
    }
}
