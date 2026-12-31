package Basics.Maths;

public class largestDigit {
    static int printlar(int n) {
        int l = 0;

        while(n > 0) {
            int last = n % 10;
            if(last > l) l = last;
            n /= 10;
        }

        return l;
    }

    static void main(String[] args) {
        int n = 274;
        System.out.print(printlar(n));
    }
}
