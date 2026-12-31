package Basics.Maths;

public class reverseNo {
    static int printreverse(int n){
        int rev = 0;

        while(n > 0) {
            int last = n % 10;
            rev = (rev * 10) + last;
            n /= 10;
        }
        return rev;
    }
    static void main(String[] args) {
        int n = 827;
        System.out.print(printreverse(n));
    }
}
