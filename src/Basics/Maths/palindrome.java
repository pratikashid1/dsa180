package Basics.Maths;

public class palindrome {
    static boolean printpalin(int n){
        int rev = 0;
        int ori = n;

        while(n > 0) {
            int last = n % 10;
            rev = (rev * 10) + last;
            n /= 10;
        }
        if(rev == ori) return true;
        else return false;
    }
    static void main(String[] args) {
        int n = 129;
        System.out.print(printpalin(n));
    }
}
