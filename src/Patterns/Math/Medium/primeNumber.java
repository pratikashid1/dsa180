package Patterns.Math.Medium;

public class primeNumber {
    static boolean isPrime(int n) {
        if(n <= 1)
            return false;

        for(int i = 2; i < n; i++)
            if(n % i == 0)
                return false;

        return true;
    }

    static void main(String[] args) {
        int n = 1;

        if(isPrime(n))
            System.out.print("true");
        else
            System.out.print("false");
    }
}
