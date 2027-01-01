package Basics.Maths;

public class primeNumber {
    static boolean isPrimeNumber(int n) {
        int cnt = 0;

        for(int i = 1; i <= n; i++) {
            if(n % i == 0) cnt++;
        }

        return cnt == 2;
    }

    static void main(String[] args) {
        int n = 14;
        System.out.print(isPrimeNumber(n));
    }
}
