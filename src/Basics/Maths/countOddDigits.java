package Basics.Maths;

public class countOddDigits {
    static int printdigits(int n) {
        int cnt = 0;

        while(n > 0) {
            int last = n % 10;
            if(last % 2 != 0) {
                cnt++;
            }
            n /= 10;
        }

        return cnt;
    }

    static void main(String[] args) {
        int n = 732;
        System.out.print(printdigits(n));
    }
}
