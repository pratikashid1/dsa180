package Patterns.Math.Medium;

public class countDigits {
    static int printCountDigits(int n) {
        if(n == 0) {
            return 1;
        }

        n = Math.abs(n);
        int count = 0;

        // Remove one digit at a time
        while(n > 0) {
            n /= 10;
            count++;
        }

        return count;
    }

    static void main(String[] args) {
        int n = 1522;
        System.out.print(printCountDigits(n));
    }
}
