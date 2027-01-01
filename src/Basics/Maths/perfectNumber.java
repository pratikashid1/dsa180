package Basics.Maths;

public class perfectNumber {
    static boolean isPerfectNumber(int n) {
        int sum = 0;
        int x = n;

        for(int i = 1; i < n; i++) {
            if(n % i == 0) sum += i;
        }

        if(sum == x) return true;
        else return false;
    }

    static void main(String[] args) {
        int n = 6;
        System.out.print(isPerfectNumber(n));
    }
}
